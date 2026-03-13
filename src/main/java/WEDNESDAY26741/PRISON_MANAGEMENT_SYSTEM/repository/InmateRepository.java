package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Inmate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * INMATE REPOSITORY
 * -----------------
 * Requirement #3: Sorting & Pagination
 * - findAll(Pageable pageable): returns a Page<Inmate> with sorting and pagination built in.
 * - Spring Data JPA handles the SQL ORDER BY and LIMIT/OFFSET automatically.
 *
 * Requirement #7: existsBy() Method
 * - existsByInmateNumber(): checks if an inmate number already exists in the DB.
 * - Spring Data JPA generates the SQL: SELECT COUNT(*) > 0 FROM inmates WHERE inmate_number = ?
 * - Returns true if inmate exists, false otherwise. Used to prevent duplicate registrations.
 *
 * Requirement #8: Province Search
 * - findByHomeLocation_ProvinceCodeOrHomeLocation_ProvinceName(): derived query method.
 * - Spring Data JPA joins inmates → locations and filters by province_code OR province_name.
 */
@Repository
public interface InmateRepository extends JpaRepository<Inmate, Long> {

    // =========================================================
    // Requirement #7: existsBy() Method
    // =========================================================
    /**
     * Checks if an inmate with the given inmate number already exists.
     * Spring generates: SELECT COUNT(*) > 0 FROM inmates WHERE inmate_number = ?
     * Used to validate uniqueness before saving a new inmate.
     *
     * @param inmateNumber the unique inmate registration number
     * @return true if exists, false otherwise
     */
    boolean existsByInmateNumber(String inmateNumber);

    /**
     * Also check existence by full name and inmate number combined.
     */
    boolean existsByFullNameAndInmateNumber(String fullName, String inmateNumber);

    // =========================================================
    // Requirement #3: Pagination & Sorting
    // =========================================================
    /**
     * Page-based search by inmate full name (case-insensitive, partial match).
     * Pageable carries: page number, page size, and Sort direction.
     * SQL: SELECT * FROM inmates WHERE LOWER(full_name) LIKE LOWER('%name%')
     *      ORDER BY [sort field] LIMIT [size] OFFSET [page * size]
     */
    Page<Inmate> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);

    /**
     * Page-based search by status (e.g., ACTIVE, RELEASED).
     */
    Page<Inmate> findByStatus(String status, Pageable pageable);

    // =========================================================
    // Requirement #8: Province-Based Search
    // =========================================================
    /**
     * Custom JPQL query for province search — using the new Rwanda administrative hierarchy.
     * This query explicitly shows the JOIN between Inmate, Location, and Village → Administrative Hierarchy.
     *
     * @param searchTerm province code or province name
     */
    @Query("SELECT i FROM Inmate i JOIN i.homeLocation l JOIN l.village v JOIN v.administrativeCell ac JOIN ac.sector sect JOIN sect.district dist JOIN dist.province prov " +
           "WHERE LOWER(prov.code) = LOWER(:searchTerm) " +
           "OR LOWER(prov.name) = LOWER(:searchTerm)")
    List<Inmate> findByProvince(@Param("searchTerm") String searchTerm);

    /**
     * Same as above but with pagination support.
     */
    @Query("SELECT i FROM Inmate i JOIN i.homeLocation l JOIN l.village v JOIN v.administrativeCell ac JOIN ac.sector sect JOIN sect.district dist JOIN dist.province prov " +
           "WHERE LOWER(prov.code) = LOWER(:searchTerm) " +
           "OR LOWER(prov.name) = LOWER(:searchTerm)")
    Page<Inmate> findByProvince(@Param("searchTerm") String searchTerm, Pageable pageable);

    /**
     * Count inmates by cell ID (used in reports).
     */
    long countByCellId(Long cellId);

    /**
     * Count active inmates.
     */
    long countByStatus(String status);
}