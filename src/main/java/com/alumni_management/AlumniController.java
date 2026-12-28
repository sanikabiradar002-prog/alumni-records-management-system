
package com.alumni_management;

import org.springframework.web.bind.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/alumni")
@CrossOrigin
public class AlumniController {

    private final JdbcTemplate jdbc;

    public AlumniController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // READ: Get all alumni
    @GetMapping
    public List<Map<String, Object>> getAllAlumni() {
        return jdbc.queryForList("SELECT * FROM alumni");
    }

    // CREATE: Add a new alumnus
    @PostMapping
    public ResponseEntity<String> addAlumni(
            @RequestBody Map<String, String> data) {

        String sql = """
            INSERT INTO alumni (name, email, batch, company)
            VALUES (?, ?, ?, ?)
            """;

        jdbc.update(sql,
                data.get("name"),
                data.get("email"),
                data.get("batch"),
                data.get("company"));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Alumni added successfully");
    }

    // UPDATE: Edit alumni details
    @PutMapping("/{id}")
    public ResponseEntity<String> updateAlumni(
            @PathVariable int id,
            @RequestBody Map<String, String> data) {

        String sql = """
            UPDATE alumni
            SET name = ?, email = ?, batch = ?, company = ?
            WHERE id = ?
            """;

        int rows = jdbc.update(sql,
                data.get("name"),
                data.get("email"),
                data.get("batch"),
                data.get("company"),
                id);

        if (rows == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Alumni updated successfully");
    }

    // DELETE: Remove an alumnus
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAlumni(
            @PathVariable int id) {

        int rows = jdbc.update(
                "DELETE FROM alumni WHERE id = ?", id);

        if (rows == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Alumni deleted successfully");
    }
}
