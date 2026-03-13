package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Staff;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository.StaffRepository;
import org.springframework.data.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * STAFF SERVICE
 * -------------
 * Business logic for staff management.
 * Handles Many-to-Many role assignments (Requirement #4).
 */
@Service
@Transactional
public class StaffService {

    @Autowired
    private StaffRepository staffRepository;

    /**
     * Save a new staff member.
     * Requirement #7: existsByBadgeNumber() prevents duplicate badge numbers.
     * Requirement #4: Many-to-Many roles are saved via CascadeType.MERGE/PERSIST.
     */
    public Staff save(Staff staff) {
        if (staffRepository.existsByBadgeNumber(staff.getBadgeNumber())) {
            throw new IllegalStateException(
                "Staff with badge number '" + staff.getBadgeNumber() + "' already exists!"
            );
        }
        return staffRepository.save(staff);
    }

    /**
     * Update existing staff member (skips existsBy for updates).
     */
    public Staff update(Staff staff) {
        return staffRepository.save(staff);
    }

    /**
     * Find by ID.
     */
    @Transactional(readOnly = true)
    public Optional<Staff> findById(Long id) {
        return staffRepository.findById(id);
    }

    /**
     * Requirement #3: Paginated and sorted list of all staff.
     */
    @Transactional(readOnly = true)
    public Page<Staff> findAllPaginated(int page, int size, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return staffRepository.findAll(pageable);
    }

    /**
     * Requirement #8: Find all staff from a province.
     */
    @Transactional(readOnly = true)
    public Page<Staff> findByProvince(String searchTerm, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("fullName").ascending());
        return staffRepository.findByProvince(searchTerm, pageable);
    }

    /**
     * Get all staff without pagination.
     */
    @Transactional(readOnly = true)
    public List<Staff> findAll() {
        return staffRepository.findAll(Sort.by("fullName").ascending());
    }

    /**
     * Delete staff by ID.
     */
    public void deleteById(Long id) {
        staffRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long countAll() {
        return staffRepository.count();
    }

    @Transactional(readOnly = true)
    public long countActiveStaff() {
        return staffRepository.countByStatus("ACTIVE");
    }
}


