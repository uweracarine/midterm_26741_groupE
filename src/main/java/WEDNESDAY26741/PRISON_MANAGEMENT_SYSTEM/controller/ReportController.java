package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.controller;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Inmate;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Staff;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service.InmateService;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service.StaffService;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private InmateService inmateService;
    @Autowired
    private StaffService staffService;

    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getPrisonStatistics() {
        Map<String, Object> stats = new HashMap<>();
        
        // Get total counts
        long totalInmates = inmateService.countAll();
        long totalStaff = staffService.countAll();
        
        // Get active counts
        long activeInmates = inmateService.countByStatus("ACTIVE");
        long activeStaff = staffService.countActiveStaff();
        
        // Get released counts
        long releasedInmates = inmateService.countByStatus("RELEASED");
        
        stats.put("totalInmates", totalInmates);
        stats.put("totalStaff", totalStaff);
        stats.put("activeInmates", activeInmates);
        stats.put("activeStaff", activeStaff);
        stats.put("releasedInmates", releasedInmates);
        
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/province-search")
    public ResponseEntity<Map<String, Object>> searchByProvince(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {

        List<Inmate> inmateResults = null;
        List<Staff> staffResults = null;

        if (search != null && !search.isBlank()) {
            inmateResults = inmateService.findByProvince(search);
            Page<Staff> staffPage = staffService.findByProvince(search, page, size);
            staffResults = staffPage.getContent();
        }

        Map<String, Object> response = new HashMap<>();
        response.put("search", search);
        response.put("inmateResults", inmateResults);
        response.put("staffResults", staffResults);

        return ResponseEntity.ok(response);
    }
}
