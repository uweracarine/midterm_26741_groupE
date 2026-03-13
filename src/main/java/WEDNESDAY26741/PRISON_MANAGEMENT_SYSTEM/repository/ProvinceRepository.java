package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Province;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ProvinceRepository extends JpaRepository<Province, Long> {
    
    /**
     * Find province by name (case-insensitive).
     */
    Optional<Province> findByNameIgnoreCase(String name);
    
    /**
     * Find province by code (case-insensitive).
     */
    Optional<Province> findByCodeIgnoreCase(String code);
    
    /**
     * Check if province exists by name.
     */
    boolean existsByNameIgnoreCase(String name);
    
    /**
     * Check if province exists by code.
     */
    boolean existsByCodeIgnoreCase(String code);
}