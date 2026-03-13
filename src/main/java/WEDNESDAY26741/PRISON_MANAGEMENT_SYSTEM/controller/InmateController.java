package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.controller;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Inmate;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Village;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service.CellService;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service.InmateService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.dto.InmateDetailDTO;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/inmates")
public class InmateController {

    @Autowired
    private InmateService inmateService;
    @Autowired
    private CellService cellService;

    @GetMapping
    public ResponseEntity<Page<Inmate>> listInmates(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "7") int size,
            @RequestParam(name = "sortField", defaultValue = "fullName") String sortField,
            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir,
            @RequestParam(name = "keyword", required = false) String keyword) {

        Page<Inmate> iPage;
        if (keyword != null && !keyword.isBlank()) {
            iPage = inmateService.searchByName(keyword, page, size);
        } else {
            iPage = inmateService.findAllPaginated(page, size, sortField, sortDir);
        }
        return ResponseEntity.ok(iPage);
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveInmate(@Valid @RequestBody Inmate inmate,
            @RequestParam(name = "cellId", required = false) Long cellId) {

        if (cellId != null) {
            cellService.findById(cellId).ifPresent(inmate::setCell);
        }
        try {
            inmateService.save(inmate);
            return ResponseEntity.status(HttpStatus.CREATED).body(inmate);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getInmate(@PathVariable("id") Long id) {
        return inmateService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateInmate(@PathVariable("id") Long id,
            @Valid @RequestBody Inmate inmate,
            @RequestParam(name = "cellId", required = false) Long cellId) {

        inmate.setId(id);
        if (cellId != null) {
            cellService.findById(cellId).ifPresent(inmate::setCell);
        }
        inmateService.update(inmate);
        return ResponseEntity.ok(inmate);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteInmate(@PathVariable("id") Long id) {
        inmateService.deleteById(id);
        return ResponseEntity.ok().body("{\"message\": \"Inmate deleted successfully!\"}");
    }

    @GetMapping("/province")
    public ResponseEntity<List<Inmate>> searchByProvince(
            @RequestParam(name = "search", required = false) String search) {
        List<Inmate> results = null;
        if (search != null && !search.isBlank()) {
            results = inmateService.findByProvince(search);
        }
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{id}/detail")
    public ResponseEntity<InmateDetailDTO> getInmateDetail(@PathVariable Long id) {
        return inmateService.findById(id)
                .map(inmate -> ResponseEntity.ok(new InmateDetailDTO(inmate)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/detail")
    public ResponseEntity<List<InmateDetailDTO>> getAllInmatesDetail() {
        List<Inmate> inmates = inmateService.findAll();
        List<InmateDetailDTO> dtoList = inmates.stream()
            .map(InmateDetailDTO::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtoList);
    }

    @PostMapping("/save-with-village")
    public ResponseEntity<?> saveInmateWithVillageName(
            @RequestParam String villageName,
            @RequestBody Inmate inmate,
            @RequestParam(name = "cellId", required = false) Long cellId) {
        
        // Find village by name
        Village village = inmateService.findVillageByName(villageName);
        if (village == null) {
            return ResponseEntity.badRequest().body("{\"error\": \"Village '" + villageName + "' not found\"}");
        }
        
        // Set the village in the location
        if (inmate.getHomeLocation() != null) {
            inmate.getHomeLocation().setVillage(village);
        }
        
        // Set cell if provided
        if (cellId != null) {
            cellService.findById(cellId).ifPresent(inmate::setCell);
        }
        
        try {
            Inmate savedInmate = inmateService.save(inmate);
            return ResponseEntity.status(HttpStatus.CREATED).body(new InmateDetailDTO(savedInmate));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
}
