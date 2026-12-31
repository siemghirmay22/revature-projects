package com.example.student;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StudentApiIntegrationTest {
    private static final String STUDENTS_URL = "/students";
    private static final String BASELINE_STUDENT =
            "{\"name\":\"Existing Student\",\"age\":25,\"email\":\"existing@example.com\"}";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    @AfterEach
    void clearStudents() throws Exception {
        JsonNode students = objectMapper.readTree(getStudents());
        for (JsonNode student : students) {
            mockMvc.perform(delete(STUDENTS_URL + "/" + student.path("id").asLong()))
                    .andExpect(status().isNoContent());
        }
    }

    @Test
    @DisplayName("RULE-001: accepts names at the minimum and maximum lengths")
    void acceptsNameLengthBoundaries() throws Exception {
        postStudent(studentJson("Amy", 20, "minimum-name@example.com"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Amy"));
        postStudent(studentJson("A".repeat(30), 20, "maximum-name@example.com"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("A".repeat(30)));
    }

    @Test
    @DisplayName("RULE-001 and RULE-007: rejects short, long, and blank names without changing students")
    void rejectsInvalidNamesWithoutChangingStudents() throws Exception {
        addBaselineStudent();
        assertRejectedPost(studentJson("Al", 20, "short-name@example.com"), 400);
        assertRejectedPost(studentJson("A".repeat(31), 20, "long-name@example.com"), 400);
        assertRejectedPost("{\"name\":\"   \",\"age\":20,\"email\":\"blank-name@example.com\"}", 400);
        assertRejectedPost("{\"age\":20,\"email\":\"missing-name@example.com\"}", 400);
    }

    @Test
    @DisplayName("RULE-002: accepts ages 18 and 60 inclusively")
    void acceptsAgeBoundaries() throws Exception {
        postStudent(studentJson("Minimum Age", 18, "minimum-age@example.com"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.age").value(18));
        postStudent(studentJson("Maximum Age", 60, "maximum-age@example.com"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.age").value(60));
    }

    @Test
    @DisplayName("RULE-002 and RULE-007: rejects ages immediately outside limits and missing age without changing students")
    void rejectsInvalidAgesWithoutChangingStudents() throws Exception {
        addBaselineStudent();
        assertRejectedPost(studentJson("Too Young", 17, "too-young@example.com"), 400);
        assertRejectedPost(studentJson("Too Old", 61, "too-old@example.com"), 400);
        assertRejectedPost("{\"name\":\"No Age\",\"email\":\"no-age@example.com\"}", 400);
    }

    @Test
    @DisplayName("RULE-003: accepts a valid email and rejects missing, blank, or invalid emails")
    void validatesEmailAndPreservesStudentsWhenRejected() throws Exception {
        addBaselineStudent();
        postStudent(studentJson("Valid Email", 20, "valid@example.com"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("valid@example.com"));
        assertRejectedPost("{\"name\":\"Missing Email\",\"age\":20}", 400);
        assertRejectedPost("{\"name\":\"Blank Email\",\"age\":20,\"email\":\" \"}", 400);
        assertRejectedPost(studentJson("Invalid Email", 20, "not-an-email"), 400);
    }

    @Test
    @DisplayName("RULE-004 and RULE-007: rejects email duplicates regardless of case without changing students")
    void rejectsCaseInsensitiveDuplicateEmailWithoutChangingStudents() throws Exception {
        addBaselineStudent();
        assertRejectedPost(studentJson("Duplicate Email", 30, "EXISTING@example.com"), 409);
    }

    @Test
    @DisplayName("RULE-005: generates a non-null unique ID for each created student")
    void generatesUniqueIds() throws Exception {
        MvcResult firstResult = postStudent(studentJson("First Student", 20, "first@example.com"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andReturn();
        MvcResult secondResult = postStudent(studentJson("Second Student", 21, "second@example.com"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andReturn();

        long firstId = objectMapper.readTree(firstResult.getResponse().getContentAsString()).path("id").asLong();
        long secondId = objectMapper.readTree(secondResult.getResponse().getContentAsString()).path("id").asLong();
        assertNotEquals(firstId, secondId);

        JsonNode allStudents = objectMapper.readTree(getStudents());
        Set<Long> ids = new HashSet<>();
        for (JsonNode student : allStudents) {
            assertTrue(ids.add(student.path("id").asLong()), "Student IDs must be unique");
        }
        assertEquals(2, allStudents.size());
    }

    @Test
    @DisplayName("RULE-005: retrieves and deletes a student with the specified success statuses")
    void retrievesAndDeletesStudent() throws Exception {
        MvcResult createResult = postStudent(studentJson("Retrieve Student", 24, "retrieve@example.com"))
                .andExpect(status().isCreated())
                .andReturn();
        long id = objectMapper.readTree(createResult.getResponse().getContentAsString()).path("id").asLong();

        mockMvc.perform(get(STUDENTS_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(id));
        mockMvc.perform(get(STUDENTS_URL + "/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("retrieve@example.com"));
        mockMvc.perform(delete(STUDENTS_URL + "/" + id))
                .andExpect(status().isNoContent());
        mockMvc.perform(get(STUDENTS_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    @DisplayName("RULE-006 and RULE-007: missing GET and DELETE return 404 without changing students")
    void missingStudentRequestsDoNotChangeStorage() throws Exception {
        addBaselineStudent();
        String beforeGet = getStudents();
        long absentId = findAbsentId(objectMapper.readTree(beforeGet));

        mockMvc.perform(get(STUDENTS_URL + "/" + absentId))
                .andExpect(status().isNotFound());
        assertEquals(beforeGet, getStudents(), "A missing GET must not change stored students");

        mockMvc.perform(delete(STUDENTS_URL + "/" + absentId))
                .andExpect(status().isNotFound());
        assertEquals(beforeGet, getStudents(), "A missing DELETE must not change stored students");
    }

    @Test
    @DisplayName("RULE-007: every rejected request leaves all existing student records unchanged")
    void rejectedRequestsPreserveExistingRecords() throws Exception {
        addBaselineStudent();
        addStudent(studentJson("Second Existing", 40, "second-existing@example.com"));

        assertRejectedPost(studentJson("Invalid Age", 61, "invalid-age@example.com"), 400);
        assertRejectedPost(studentJson("Duplicate Email", 19, "EXISTING@example.com"), 409);
    }

    private ResultActions postStudent(String json) throws Exception {
        return mockMvc.perform(post(STUDENTS_URL)
                        .contentType("application/json")
                        .content(json));
    }

    private void addBaselineStudent() throws Exception {
        addStudent(BASELINE_STUDENT);
    }

    private void addStudent(String json) throws Exception {
        postStudent(json).andExpect(status().isCreated());
    }

    private void assertRejectedPost(String json, int expectedStatus) throws Exception {
        String before = getStudents();
        mockMvc.perform(post(STUDENTS_URL)
                        .contentType("application/json")
                        .content(json))
                .andExpect(status().is(expectedStatus));
        assertEquals(before, getStudents(), "A rejected POST must not change stored students");
    }

    private String getStudents() throws Exception {
        return mockMvc.perform(get(STUDENTS_URL))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
    }

    private long findAbsentId(JsonNode students) {
        long candidate = 0;
        while (containsId(students, candidate)) {
            candidate++;
        }
        return candidate;
    }

    private boolean containsId(JsonNode students, long id) {
        for (JsonNode student : students) {
            if (student.path("id").asLong() == id) {
                return true;
            }
        }
        return false;
    }

    private String studentJson(String name, int age, String email) {
        return "{\"name\":\"" + name + "\",\"age\":" + age + ",\"email\":\"" + email + "\"}";
    }
}
