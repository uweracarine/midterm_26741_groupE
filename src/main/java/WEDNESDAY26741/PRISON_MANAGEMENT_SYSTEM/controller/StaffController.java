package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.controller;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Staff;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service.RoleService;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service.StaffService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    @Autowired
    private StaffService staffService;
    @Autowired
    private RoleService roleService;

    @GetMapping
    public ResponseEntity<Page<Staff>> listStaff(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "7") int size,
            @RequestParam(name = "sortField", defaultValue = "fullName") String sortField,
            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir) {

        Page<Staff> staffPage = staffService.findAllPaginated(page, size, sortField, sortDir);
        return ResponseEntity.ok(staffPage);
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveStaff(@Valid @RequestBody Staff staff,
            @RequestParam(name = "roleIds", required = false) java.util.List<Long> roleIds) {

        if (roleIds != null) {
            java.util.Set<WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Role> roles = new HashSet<>();
            roleIds.forEach(id -> roleService.findById(id).ifPresent(roles::add));
            staff.setRoles(roles);
        }
        try {
            staffService.save(staff);
            return ResponseEntity.status(HttpStatus.CREATED).body(staff);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStaff(@PathVariable("id") Long id) {
        return staffService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStaff(@PathVariable("id") Long id,
            @Valid @RequestBody Staff staff,
            @RequestParam(name = "roleIds", required = false) java.util.List<Long> roleIds) {

        staff.setId(id);
        if (roleIds != null) {
            java.util.Set<WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Role> roles = new HashSet<>();
            roleIds.forEach(rid -> roleService.findById(rid).ifPresent(roles::add));
            staff.setRoles(roles);
        } else {
            staff.setRoles(new HashSet<>());
        }
        staffService.update(staff);
        return ResponseEntity.ok(staff);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStaff(@PathVariable("id") Long id) {
        staffService.deleteById(id);
        return ResponseEntity.ok().body("{\"message\": \"Staff member removed successfully!\"}");
    }
}
