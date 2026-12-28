package com.alumni_management;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employers")
public class EmployerController {

    private final JdbcTemplate jdbc;

    public EmployerController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping
    public List<Map<String, Object>> getEmployers() {
        return jdbc.queryForList(
            "SELECT * FROM employers ORDER BY id DESC"
        );
    }

    @PostMapping
    public String addEmployer(@RequestBody Map<String, Object> data) {
        jdbc.update(
            "INSERT INTO employers (company_name, industry, location) VALUES (?, ?, ?)",
            data.get("companyName"),
            data.get("industry"),
            data.get("location")
        );

        return "Employer added successfully";
    }

    @PutMapping("/{id}")
    public String updateEmployer(
            @PathVariable int id,
            @RequestBody Map<String, Object> data) {

        int result = jdbc.update(
            "UPDATE employers SET company_name=?, industry=?, location=? WHERE id=?",
            data.get("companyName"),
            data.get("industry"),
            data.get("location"),
            id
        );

        return result > 0 ? "Employer updated successfully" : "Employer not found";
    }

    @DeleteMapping("/{id}")
    public String deleteEmployer(@PathVariable int id) {
        int result = jdbc.update(
            "DELETE FROM employers WHERE id=?",
            id
        );

        return result > 0 ? "Employer deleted successfully" : "Employer not found";
    }
}
