package com.example.student.repository;

import com.example.student.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepository {
    private final List<Student> students = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public synchronized Student save(Student student) {
        student.setId(nextId.getAndIncrement());
        students.add(student);
        return student;
    }

    public synchronized List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public synchronized Optional<Student> findById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst();
    }

    public synchronized boolean existsByEmailIgnoreCase(String email) {
        return students.stream()
                .anyMatch(student -> student.getEmail().equalsIgnoreCase(email));
    }

    public synchronized boolean deleteById(Long id) {
        return students.removeIf(student -> student.getId().equals(id));
    }
}
