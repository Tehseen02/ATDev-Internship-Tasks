package com.atdev.task1_student_crud_db;

import org.springframework.stereotype.Repository;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Repository
public class StudentRepository {
    private final Path file = Path.of("students.json");

    public synchronized List<Student> findAll() {
        if (!Files.exists(file)) return new ArrayList<>();
        try {
            String json = Files.readString(file);
            List<Student> list = new ArrayList<>();
            Matcher m = Pattern.compile("\\{([^}]*)\\}").matcher(json);
            while (m.find()) {
                String obj = m.group(1);
                Student s = new Student();
                s.setId(Long.parseLong(extract(obj, "id")));
                s.setName(extract(obj, "name"));
                s.setEmail(extract(obj, "email"));
                s.setCourse(extract(obj, "course"));
                list.add(s);
            }
            return list;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized Optional<Student> findById(Long id) {
        return findAll().stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public synchronized Student save(Student student) {
        List<Student> list = findAll();
        if (student.getId() == null) {
            long nextId = list.stream().mapToLong(Student::getId).max().orElse(0) + 1;
            student.setId(nextId);
            list.add(student);
        } else {
            list.removeIf(s -> s.getId().equals(student.getId()));
            list.add(student);
        }
        writeAll(list);
        return student;
    }

    public synchronized void deleteById(Long id) {
        List<Student> list = findAll();
        list.removeIf(s -> s.getId().equals(id));
        writeAll(list);
    }

    private void writeAll(List<Student> list) {
        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            sb.append("  {\"id\": ").append(s.getId())
              .append(", \"name\": \"").append(escape(s.getName()))
              .append("\", \"email\": \"").append(escape(s.getEmail()))
              .append("\", \"course\": \"").append(escape(s.getCourse()))
              .append("\"}");
            if (i < list.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]\n");
        try {
            Files.writeString(file, sb.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private String extract(String obj, String field) {
        Matcher m = Pattern.compile("\"" + field + "\"\\s*:\\s*\"?([^\",}]*)\"?").matcher(obj);
        return m.find() ? m.group(1).replace("\\\"", "\"").replace("\\\\", "\\") : "";
    }

    private String escape(String value) {
        return value == null ? "" : value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}