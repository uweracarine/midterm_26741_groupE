package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.District;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DistrictRepository extends JpaRepository<District, Long> {
    
    /**
     * Find district by name and province (case-insensitive).
     */
    Optional<District> findByNameIgnoreCaseAndProvinceId(String name, Long provinceId);
    
    /**
     * Find district by code (case-insensitive).
     */
    Optional<District> findByCodeIgnoreCase(String code);
    
    /**
     * Find all districts by province ID.
     */
    List<District> findByProvinceId(Long provinceId);
    
    /**
     * Check if district exists by name and province.
     */
    boolean existsByNameIgnoreCaseAndProvinceId(String name, Long provinceId);
    
    /**
     * Check if district exists by code.
     */
    boolean existsByCodeIgnoreCase(String code);
}