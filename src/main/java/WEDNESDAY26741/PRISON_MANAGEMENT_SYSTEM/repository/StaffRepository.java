package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Staff;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * STAFF REPOSITORY
 * ----------------
 * Requirement #3: Sorting & Pagination — all findAll() calls return Page<Staff>
 * Requirement #7: existsByBadgeNumber() — checks for duplicate badge numbers
 * Requirement #8: Province search — find staff by province code or name
 */
@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {

    // =========================================================
    // Requirement #7: existsBy() Method
    // =========================================================
    /**
     * Checks if a staff member with the given badge number already exists.
     * Prevents duplicate badge number registration.
     * Generated SQL: SELECT COUNT(*) > 0 FROM staff WHERE badge_number = ?
     */
    boolean existsByBadgeNumber(String badgeNumber);

    /**
     * Checks if email is already registered.
     */
    boolean existsByEmail(String email);

    // =========================================================
    // Requirement #3: Sorting & Pagination
    // =========================================================
    /**
     * Search staff by name with pagination support.
     */
    Page<Staff> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);

    /**
     * Filter staff by department with pagination.
     */
    Page<Staff> findByDepartment(String department, Pageable pageable);

    /**
     * Filter staff by status (ACTIVE, ON_LEAVE, TERMINATED) with pagination.
     */
    Page<Staff> findByStatus(String status, Pageable pageable);

    // =========================================================
    // Requirement #8: Province-Based Search
    // =========================================================
    /**
     * Custom JPQL province search for staff using the Rwanda administrative hierarchy.
     * Navigates: Staff → homeLocation → village → administrativeCell → sector → district → province
     */
    @Query("SELECT s FROM Staff s JOIN s.homeLocation l JOIN l.village v JOIN v.administrativeCell ac JOIN ac.sector sect JOIN sect.district dist JOIN dist.province prov " +
           "WHERE LOWER(prov.code) = LOWER(:searchTerm) " +
           "OR LOWER(prov.name) = LOWER(:searchTerm)")
    List<Staff> findByProvince(@Param("searchTerm") String searchTerm);

    /**
     * Custom JPQL province search returning a paginated result.
     */
    @Query("SELECT s FROM Staff s JOIN s.homeLocation l JOIN l.village v JOIN v.administrativeCell ac JOIN ac.sector sect JOIN sect.district dist JOIN dist.province prov " +
           "WHERE LOWER(prov.code) = LOWER(:searchTerm) " +
           "OR LOWER(prov.name) = LOWER(:searchTerm)")
    Page<Staff> findByProvince(@Param("searchTerm") String searchTerm, Pageable pageable);

    /**
     * Count staff by department (for dashboard stats).
     */
    long countByDepartment(String department);

    /**
     * Count active staff members.
     */
    long countByStatus(String status);
}
