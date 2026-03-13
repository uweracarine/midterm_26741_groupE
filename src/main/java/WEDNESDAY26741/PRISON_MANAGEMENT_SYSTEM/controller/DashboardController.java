package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.controller;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private InmateService inmateService;
    @Autowired
    private StaffService staffService;
    @Autowired
    private CellService cellService;
    @Autowired
    private VisitationService visitationService;

    @GetMapping
    public ResponseEntity<Map<String, Long>> dashboard() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("totalInmates", inmateService.countAll());
        stats.put("activeInmates", inmateService.countByStatus("ACTIVE"));
        stats.put("releasedInmates", inmateService.countByStatus("RELEASED"));
        stats.put("totalStaff", staffService.countAll());
        stats.put("activeStaff", staffService.countActiveStaff());
        stats.put("totalCells", cellService.countAll());
        stats.put("availableCells", cellService.countAvailableCells());
        stats.put("totalVisits", visitationService.countAll());
        stats.put("pendingVisits", visitationService.countPendingVisits());

        return ResponseEntity.ok(stats);
    }
}
