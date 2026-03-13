package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.VisitationRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * VISITATION RECORD REPOSITORY
 * ----------------------------
 * Requirement #3: Sorting & Pagination via Pageable.
 * Demonstrates additional Many-to-One query navigation.
 */
@Repository
public interface VisitationRecordRepository extends JpaRepository<VisitationRecord, Long> {

    /**
     * Find all visitation records for a specific inmate (Many-to-One navigation).
     * Demonstrates One-to-Many from Inmate's perspective.
     */
    Page<VisitationRecord> findByInmateId(Long inmateId, Pageable pageable);

    /**
     * Find all visitations on a specific date with pagination.
     */
    Page<VisitationRecord> findByVisitDate(LocalDate visitDate, Pageable pageable);

    /**
     * Find visitations by status: PENDING, APPROVED, DENIED, COMPLETED.
     */
    Page<VisitationRecord> findByStatus(String status, Pageable pageable);

    /**
     * Find by visitor name containing text (case-insensitive search).
     */
    Page<VisitationRecord> findByVisitorNameContainingIgnoreCase(String visitorName, Pageable pageable);

    /**
     * Count visitations by status (for dashboard reports).
     */
    long countByStatus(String status);

    /**
     * Get all visitations within a date range (useful for reports).
     */
    List<VisitationRecord> findByVisitDateBetween(LocalDate start, LocalDate end);

    /**
     * Count visitations for a specific inmate.
     */
    long countByInmateId(Long inmateId);
}
