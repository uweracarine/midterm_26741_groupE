package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.controller;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.VisitationRecord;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service.InmateService;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service.VisitationService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/visitation")
public class VisitationController {

    @Autowired
    private VisitationService visitationService;

    @GetMapping
    public ResponseEntity<Page<VisitationRecord>> listVisitations(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "8") int size,
            @RequestParam(name = "sortField", defaultValue = "visitDate") String sortField,
            @RequestParam(name = "sortDir", defaultValue = "desc") String sortDir) {

        Page<VisitationRecord> vPage = visitationService.findAllPaginated(page, size, sortField, sortDir);
        return ResponseEntity.ok(vPage);
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveVisitation(@Valid @RequestBody VisitationRecord record) {
        visitationService.save(record);
        return ResponseEntity.status(HttpStatus.CREATED).body(record);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getVisitation(@PathVariable("id") Long id) {
        return visitationService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateVisitation(@PathVariable("id") Long id,
            @Valid @RequestBody VisitationRecord record) {
        record.setId(id);
        visitationService.update(record);
        return ResponseEntity.ok(record);
    }

    @PutMapping("/approve/{id}")
    public ResponseEntity<?> approveVisit(@PathVariable("id") Long id) {
        return visitationService.findById(id).map(v -> {
            v.setStatus("APPROVED");
            visitationService.update(v);
            return ResponseEntity.ok(v);
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/deny/{id}")
    public ResponseEntity<?> denyVisit(@PathVariable("id") Long id) {
        return visitationService.findById(id).map(v -> {
            v.setStatus("DENIED");
            visitationService.update(v);
            return ResponseEntity.ok(v);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteVisitation(@PathVariable("id") Long id) {
        visitationService.deleteById(id);
        return ResponseEntity.ok().body("{\"message\": \"Visitation record deleted!\"}");
    }
}
