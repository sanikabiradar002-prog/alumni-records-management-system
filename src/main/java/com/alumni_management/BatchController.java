
package com.alumni_management;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/batches")
@CrossOrigin
public class BatchController {

    private final JdbcTemplate jdbc;

    public BatchController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping
    public List<Map<String, Object>> getBatches() {
        return jdbc.queryForList(
            "SELECT * FROM batches ORDER BY id DESC"
        );
    }

    @PostMapping
    public String addBatch(@RequestBody Map<String, Object> data) {
        jdbc.update(
            "INSERT INTO batches (batch_name, graduation_year, department) VALUES (?, ?, ?)",
            data.get("batchName"),
            data.get("graduationYear"),
            data.get("department")
        );

        return "Batch added successfully";
    }

    @PutMapping("/{id}")
    public String updateBatch(
            @PathVariable int id,
            @RequestBody Map<String, Object> data) {

        int result = jdbc.update(
            "UPDATE batches SET batch_name=?, graduation_year=?, department=? WHERE id=?",
            data.get("batchName"),
            data.get("graduationYear"),
            data.get("department"),
            id
        );

        return result > 0 ? "Batch updated successfully" : "Batch not found";
    }

    @DeleteMapping("/{id}")
    public String deleteBatch(@PathVariable int id) {
        int result = jdbc.update(
            "DELETE FROM batches WHERE id=?",
            id
        );

        return result > 0 ? "Batch deleted successfully" : "Batch not found";
    }
}
