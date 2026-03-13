package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.AdministrativeCell;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AdministrativeCellRepository extends JpaRepository<AdministrativeCell, Long> {
    
    /**
     * Find administrative cell by name and sector (case-insensitive).
     */
    Optional<AdministrativeCell> findByNameIgnoreCaseAndSectorId(String name, Long sectorId);
    
    /**
     * Find administrative cell by code (case-insensitive).
     */
    Optional<AdministrativeCell> findByCodeIgnoreCase(String code);
    
    /**
     * Find all administrative cells by sector ID.
     */
    List<AdministrativeCell> findBySectorId(Long sectorId);
    
    /**
     * Check if administrative cell exists by name and sector.
     */
    boolean existsByNameIgnoreCaseAndSectorId(String name, Long sectorId);
    
    /**
     * Check if administrative cell exists by code.
     */
    boolean existsByCodeIgnoreCase(String code);
}