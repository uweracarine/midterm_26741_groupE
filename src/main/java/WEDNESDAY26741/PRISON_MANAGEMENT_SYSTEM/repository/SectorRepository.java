package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Sector;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SectorRepository extends JpaRepository<Sector, Long> {
    
    /**
     * Find sector by name and district (case-insensitive).
     */
    Optional<Sector> findByNameIgnoreCaseAndDistrictId(String name, Long districtId);
    
    /**
     * Find sector by code (case-insensitive).
     */
    Optional<Sector> findByCodeIgnoreCase(String code);
    
    /**
     * Find all sectors by district ID.
     */
    List<Sector> findByDistrictId(Long districtId);
    
    /**
     * Check if sector exists by name and district.
     */
    boolean existsByNameIgnoreCaseAndDistrictId(String name, Long districtId);
    
    /**
     * Check if sector exists by code.
     */
    boolean existsByCodeIgnoreCase(String code);
}