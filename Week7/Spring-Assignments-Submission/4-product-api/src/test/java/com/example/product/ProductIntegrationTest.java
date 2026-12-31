package com.example.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.product.repository.ProductRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

@SpringBootTest
@AutoConfigureMockMvc
class ProductIntegrationTest {

    private static final String CASE = "{displayName} [{arguments}]";
    private static final String URL = "/api/products";
    private static final String URL_BY_ID = "/api/products/{id}";
    private static final long UNKNOWN_ID = 999999L;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void clearProducts() {
        productRepository.deleteAll();
    }

    // ---------- RULE-001: name ----------

    @ParameterizedTest(name = CASE)
    @ValueSource(ints = {3, 50})
    @DisplayName("RULE-001: Accept name at the length limits")
    void shouldAcceptNameAtLimits(int length) throws Exception {
        assertAccepted("name", "a".repeat(length));
    }

    @ParameterizedTest(name = CASE)
    @ValueSource(ints = {0, 2, 51})
    @DisplayName("RULE-001: Reject name outside the length limits")
    void shouldRejectNameOutsideLimits(int length) throws Exception {
        assertRejected("name", "a".repeat(length));
    }

    @ParameterizedTest(name = CASE)
    @NullSource
    @ValueSource(strings = {"     ", "  ab  "})
    @DisplayName("RULE-001: Reject missing, blank, or space-padded short name")
    void shouldRejectMissingOrPaddedShortName(String name) throws Exception {
        assertRejected("name", name);
    }

    @Test
    @DisplayName("RULE-001: Outer spaces do not count toward the maximum length")
    void shouldIgnoreOuterSpacesAtMaximumLength() throws Exception {
        send(post(URL), productWith("name", "  " + "a".repeat(50) + "  ")).andExpect(status().isCreated());
    }

    // ---------- RULE-002: price ----------

    @ParameterizedTest(name = CASE)
    @ValueSource(doubles = {0.01, 99999.99, 100000})
    @DisplayName("RULE-002: Accept price above 0 and up to 100000")
    void shouldAcceptPriceWithinLimits(double price) throws Exception {
        assertAccepted("price", price);
    }

    @ParameterizedTest(name = CASE)
    @NullSource
    @ValueSource(doubles = {-0.01, 0, 100000.01})
    @DisplayName("RULE-002: Reject price outside the limits")
    void shouldRejectPriceOutsideLimits(Double price) throws Exception {
        assertRejected("price", price);
    }

    // ---------- RULE-003: quantity ----------

    @ParameterizedTest(name = CASE)
    @ValueSource(ints = {0, 1, 999, 1000})
    @DisplayName("RULE-003: Accept quantity from 0 to 1000")
    void shouldAcceptQuantityWithinLimits(int quantity) throws Exception {
        assertAccepted("quantity", quantity);
    }

    @ParameterizedTest(name = CASE)
    @NullSource
    @ValueSource(ints = {-1, 1001})
    @DisplayName("RULE-003: Reject quantity outside 0 to 1000")
    void shouldRejectQuantityOutsideLimits(Integer quantity) throws Exception {
        assertRejected("quantity", quantity);
    }

    // ---------- RULE-004: category ----------

    @ParameterizedTest(name = CASE)
    @ValueSource(strings = {"ELECTRONICS", "BOOKS", "CLOTHING", "GROCERY"})
    @DisplayName("RULE-004: Accept allowed categories")
    void shouldAcceptAllowedCategories(String category) throws Exception {
        assertAccepted("category", category);
    }

    @ParameterizedTest(name = CASE)
    @NullSource
    @ValueSource(strings = {"", "TOYS"})
    @DisplayName("RULE-004: Reject missing or unknown category")
    void shouldRejectInvalidCategory(String category) throws Exception {
        assertRejected("category", category);
    }

    // ---------- RULE-005: duplicates ----------

    @ParameterizedTest(name = CASE)
    @ValueSource(strings = {"Laptop", "LAPTOP", "laptop"})
    @DisplayName("RULE-005: Reject duplicate name and category, ignoring case")
    void shouldRejectDuplicateProduct(String name) throws Exception {
        createProduct("Laptop");
        List<Map<String, Object>> before = databaseRows();

        send(post(URL), productWith("name", name)).andExpect(status().isConflict());

        assertEquals(before, databaseRows());
    }

    @Test
    @DisplayName("RULE-005: Accept the same name in a different category")
    void shouldAcceptSameNameInDifferentCategory() throws Exception {
        createProduct("Laptop");
        Map<String, Object> product = productWith("name", "Laptop");
        product.put("category", "BOOKS");

        send(post(URL), product).andExpect(status().isCreated());

        assertEquals(2, databaseRows().size());
    }

    // ---------- RULE-006: retrieve ----------

    @Test
    @DisplayName("RULE-006: Return an existing product")
    void shouldReturnExistingProduct() throws Exception {
        long id = createProduct("Laptop");

        mockMvc.perform(get(URL_BY_ID, id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("Laptop"))
                .andExpect(jsonPath("$.description").value("Sample description"))
                .andExpect(jsonPath("$.price").value(500.0))
                .andExpect(jsonPath("$.quantity").value(10))
                .andExpect(jsonPath("$.category").value("ELECTRONICS"));
    }

    @Test
    @DisplayName("RULE-006: Return 404 for an unknown product")
    void shouldReturnNotFoundForUnknownProduct() throws Exception {
        mockMvc.perform(get(URL_BY_ID, UNKNOWN_ID)).andExpect(status().isNotFound());
    }

    // ---------- RULE-007: update ----------

    @Test
    @DisplayName("RULE-007: Update an existing product")
    void shouldUpdateExistingProduct() throws Exception {
        long id = createProduct("Laptop");
        Map<String, Object> changes = productWith("name", "Novel");
        changes.put("description", "Updated");
        changes.put("price", 20.5);
        changes.put("quantity", 7);
        changes.put("category", "BOOKS");

        send(put(URL_BY_ID, id), changes).andExpect(status().isOk());

        mockMvc.perform(get(URL_BY_ID, id))
                .andExpect(jsonPath("$.name").value("Novel"))
                .andExpect(jsonPath("$.description").value("Updated"))
                .andExpect(jsonPath("$.price").value(20.5))
                .andExpect(jsonPath("$.quantity").value(7))
                .andExpect(jsonPath("$.category").value("BOOKS"));
    }

    @Test
    @DisplayName("RULE-007: Return 404 when updating an unknown product")
    void shouldReturnNotFoundWhenUpdatingUnknownProduct() throws Exception {
        createProduct("Laptop");
        List<Map<String, Object>> before = databaseRows();

        send(put(URL_BY_ID, UNKNOWN_ID), productWith("name", "Tablet")).andExpect(status().isNotFound());

        assertEquals(before, databaseRows());
    }

    @Test
    @DisplayName("RULE-005, RULE-007: Reject an update that would duplicate another product")
    void shouldRejectUpdateThatCreatesDuplicate() throws Exception {
        createProduct("Laptop");
        long tabletId = createProduct("Tablet");
        List<Map<String, Object>> before = databaseRows();

        send(put(URL_BY_ID, tabletId), productWith("name", "LAPTOP")).andExpect(status().isConflict());

        assertEquals(before, databaseRows());
    }

    // ---------- RULE-008: delete ----------

    @Test
    @DisplayName("RULE-008: Delete an existing product")
    void shouldDeleteExistingProduct() throws Exception {
        long id = createProduct("Laptop");

        mockMvc.perform(delete(URL_BY_ID, id)).andExpect(status().isNoContent());

        assertEquals(0, databaseRows().size());
    }

    @Test
    @DisplayName("RULE-008: Return 404 when deleting an unknown product")
    void shouldReturnNotFoundWhenDeletingUnknownProduct() throws Exception {
        createProduct("Laptop");
        List<Map<String, Object>> before = databaseRows();

        mockMvc.perform(delete(URL_BY_ID, UNKNOWN_ID)).andExpect(status().isNotFound());

        assertEquals(before, databaseRows());
    }

    // ---------- RULE-009: data integrity ----------

    @Test
    @DisplayName("RULE-009: One invalid field stops the whole update")
    void shouldNotPartiallyUpdateProduct() throws Exception {
        long id = createProduct("Laptop");
        List<Map<String, Object>> before = databaseRows();
        Map<String, Object> changes = productWith("name", "New name");
        changes.put("price", 900.0);
        changes.put("quantity", 1001);

        send(put(URL_BY_ID, id), changes).andExpect(status().isBadRequest());

        assertEquals(before, databaseRows());
    }

    @Test
    @DisplayName("RULE-009: Product ID stays the same during an update")
    void shouldKeepProductIdDuringUpdate() throws Exception {
        long id = createProduct("Laptop");
        Map<String, Object> changes = productWith("name", "Tablet");
        changes.put("id", UNKNOWN_ID);

        send(put(URL_BY_ID, id), changes)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));

        assertEquals(1, databaseRows().size());
        mockMvc.perform(get(URL_BY_ID, id)).andExpect(status().isOk());
    }

    // ---------- RULE-010: listing ----------

    @Test
    @DisplayName("RULE-010: Return all products")
    void shouldReturnAllProducts() throws Exception {
        createProduct("Laptop");
        createProduct("Tablet");

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("RULE-010: Return an empty array when there are no products")
    void shouldReturnEmptyArray() throws Exception {
        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }

    // ---------- helpers ----------

    private void assertAccepted(String field, Object value) throws Exception {
        send(post(URL), productWith(field, value))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$." + field).value(value));
        assertEquals(1, databaseRows().size());
    }

    // Sends the bad value as a create and as an update, and checks the table after each
    private void assertRejected(String field, Object value) throws Exception {
        long id = createProduct("Existing");
        List<Map<String, Object>> before = databaseRows();

        send(post(URL), productWith(field, value)).andExpect(status().isBadRequest());
        assertEquals(before, databaseRows());

        send(put(URL_BY_ID, id), productWith(field, value)).andExpect(status().isBadRequest());
        assertEquals(before, databaseRows());
    }

    private long createProduct(String name) throws Exception {
        String response = send(post(URL), productWith("name", name))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return objectMapper.readTree(response).get("id").asLong();
    }

    private Map<String, Object> productWith(String field, Object value) {
        Map<String, Object> product = new HashMap<>();
        product.put("name", "Sample product");
        product.put("description", "Sample description");
        product.put("price", 500.0);
        product.put("quantity", 10);
        product.put("category", "ELECTRONICS");
        product.put(field, value);
        return product;
    }

    private ResultActions send(MockHttpServletRequestBuilder request, Map<String, Object> body) throws Exception {
        return mockMvc.perform(request
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)));
    }

    private List<Map<String, Object>> databaseRows() {
        return jdbcTemplate.queryForList("SELECT * FROM products ORDER BY id");
    }
}
