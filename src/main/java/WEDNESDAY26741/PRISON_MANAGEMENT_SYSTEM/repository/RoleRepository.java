package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * ROLE REPOSITORY
 * ---------------
 * Standard repository for Role entity.
 * Used in Many-to-Many management with Staff.
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    /**
     * Find a role by its name.
     */
    Optional<Role> findByName(String name);

    /**
     * Check if a role with the given name exists.
     * Requirement #7: existsBy() usage.
     */
    boolean existsByName(String name);
}
