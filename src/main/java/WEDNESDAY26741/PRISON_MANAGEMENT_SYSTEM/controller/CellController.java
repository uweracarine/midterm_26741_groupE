package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.controller;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Cell;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service.CellService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/cells")
public class CellController {

    @Autowired
    private CellService cellService;

    @GetMapping
    public ResponseEntity<Page<Cell>> listCells(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "8") int size,
            @RequestParam(name = "sortField", defaultValue = "cellNumber") String sortField,
            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir) {

        Page<Cell> cellPage = cellService.findAllPaginated(page, size, sortField, sortDir);
        return ResponseEntity.ok(cellPage);
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveCell(@Valid @RequestBody Cell cell) {
        try {
            cellService.save(cell);
            return ResponseEntity.status(HttpStatus.CREATED).body(cell);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCell(@PathVariable("id") Long id) {
        return cellService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCell(@PathVariable("id") Long id, @Valid @RequestBody Cell cell) {
        cell.setId(id);
        cellService.update(cell);
        return ResponseEntity.ok(cell);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCell(@PathVariable("id") Long id) {
        try {
            cellService.deleteById(id);
            return ResponseEntity.ok().body("{\"message\": \"Cell deleted successfully!\"}");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"error\": \"Cannot delete cell — it may have inmates assigned.\"}");
        }
    }
}
