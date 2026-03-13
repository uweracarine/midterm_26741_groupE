package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Cell;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * CELL REPOSITORY
 * ---------------
 * Provides standard CRUD operations for cells (One side of One-to-Many with Inmate).
 * Requirement #3: Sorting & Pagination via Pageable parameter.
 */
@Repository
public interface CellRepository extends JpaRepository<Cell, Long> {

    /**
     * Check if a cell number already exists — prevent duplicate cell numbers.
     * Requirement #7: existsBy() pattern.
     */
    boolean existsByCellNumber(String cellNumber);

    /**
     * Find cells by block name with pagination.
     * "findByBlock" is a derived query: SELECT * FROM cells WHERE block = ?
     */
    Page<Cell> findByBlock(String block, Pageable pageable);

    /**
     * Find cells by status (AVAILABLE, OCCUPIED, MAINTENANCE) with pagination.
     */
    Page<Cell> findByStatus(String status, Pageable pageable);

    /**
     * Count cells by status for the dashboard report.
     */
    long countByStatus(String status);
}
