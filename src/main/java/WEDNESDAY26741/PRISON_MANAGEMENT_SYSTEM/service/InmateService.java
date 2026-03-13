package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Inmate;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Village;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository.InmateRepository;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository.VillageRepository;
import org.springframework.data.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * INMATE SERVICE
 * --------------
 * Business logic layer for inmate management.
 *
 * This service class sits between the Controller (web layer) and
 * the Repository (database layer). It encapsulates business rules.
 *
 * @Transactional ensures database operations are atomic â€”
 * if an error occurs mid-way, all changes are rolled back.
 */
@Service
@Transactional
public class InmateService {

    @Autowired
    private InmateRepository inmateRepository;
    
    @Autowired
    private VillageRepository villageRepository;

    /**
     * Save a new inmate â€” also saves their Location (via CascadeType.ALL).
     * Requirement #2: Location is saved here automatically because of cascade.
     * Requirement #7: existsBy() is checked BEFORE saving to prevent duplicates.
     *
     * @throws IllegalStateException if the inmate number already exists
     */
    public Inmate save(Inmate inmate) {
        // Requirement #7: Check if inmate number already exists
        if (inmateRepository.existsByInmateNumber(inmate.getInmateNumber())) {
            throw new IllegalStateException(
                "Inmate with number '" + inmate.getInmateNumber() + "' already exists!"
            );
        }
        // Set admission date to today if not provided
        if (inmate.getAdmissionDate() == null) {
            inmate.setAdmissionDate(LocalDate.now());
        }
        // Requirement #2: Location is saved automatically via CascadeType.ALL
        return inmateRepository.save(inmate);
    }

    /**
     * Update an existing inmate (skips the existsBy check for updates).
     */
    public Inmate update(Inmate inmate) {
        return inmateRepository.save(inmate);
    }

    /**
     * Find inmate by ID.
     */
    @Transactional(readOnly = true)
    public Optional<Inmate> findById(Long id) {
        return inmateRepository.findById(id);
    }

    /**
     * Requirement #3: Get paginated and sorted list of all inmates.
     *
     * How Pageable works:
     * - PageRequest.of(page, size, sort) creates a Pageable object.
     * - 'page' = which page (0-indexed)
     * - 'size' = records per page
     * - 'Sort' = field to sort by, direction (ASC/DESC)
     * - Spring Data JPA automatically adds LIMIT and OFFSET to the SQL query.
     *
     * @param page page number (0-indexed)
     * @param size records per page
     * @param sortField database field to sort by
     * @param sortDir "asc" or "desc"
     * @return Page<Inmate> containing inmates + pagination metadata
     */
    @Transactional(readOnly = true)
    public Page<Inmate> findAllPaginated(int page, int size, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return inmateRepository.findAll(pageable);
    }

    /**
     * Search inmates by name with pagination.
     */
    @Transactional(readOnly = true)
    public Page<Inmate> searchByName(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("fullName").ascending());
        return inmateRepository.findByFullNameContainingIgnoreCase(name, pageable);
    }

    /**
     * Requirement #8: Find inmates by province (code OR name).
     * Delegates to the repository's derived query method.
     */
    @Transactional(readOnly = true)
    public List<Inmate> findByProvince(String searchTerm) {
        // Try both: search the same term as code AND name
        return inmateRepository.findByProvince(searchTerm);
    }

    /**
     * Get all inmates without pagination (for exports/reports).
     */
    @Transactional(readOnly = true)
    public List<Inmate> findAll() {
        return inmateRepository.findAll(Sort.by("fullName").ascending());
    }

    /**
     * Delete an inmate by ID.
     */
    public void deleteById(Long id) {
        inmateRepository.deleteById(id);
    }

    /**
     * Dashboard statistics: count by status.
     */
    @Transactional(readOnly = true)
    public long countByStatus(String status) {
        return inmateRepository.countByStatus(status);
    }

    @Transactional(readOnly = true)
    public long countAll() {
        return inmateRepository.count();
    }

    /**
     * Find village by name for automatic hierarchy linking
     */
    @Transactional(readOnly = true)
    public Village findVillageByName(String villageName) {
        return villageRepository.findByName(villageName).orElse(null);
    }

    /**
     * Find village by code for automatic hierarchy linking
     */
    @Transactional(readOnly = true)
    public Village findVillageByCode(String villageCode) {
        return villageRepository.findByCode(villageCode).orElse(null);
    }
}


