package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.VisitationRecord;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository.VisitationRecordRepository;
import org.springframework.data.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VisitationService {

    @Autowired
    private VisitationRecordRepository visitationRepository;

    public VisitationRecord save(VisitationRecord record) {
        return visitationRepository.save(record);
    }

    public VisitationRecord update(VisitationRecord record) {
        return visitationRepository.save(record);
    }

    @Transactional(readOnly = true)
    public Optional<VisitationRecord> findById(Long id) {
        return visitationRepository.findById(id);
    }

    /**
     * Requirement #3: Paginated list of visitation records sorted by visitDate.
     */
    @Transactional(readOnly = true)
    public Page<VisitationRecord> findAllPaginated(int page, int size, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return visitationRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Page<VisitationRecord> findByInmate(Long inmateId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("visitDate").descending());
        return visitationRepository.findByInmateId(inmateId, pageable);
    }

    @Transactional(readOnly = true)
    public List<VisitationRecord> findAll() {
        return visitationRepository.findAll(Sort.by("visitDate").descending());
    }

    public void deleteById(Long id) {
        visitationRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long countAll() {
        return visitationRepository.count();
    }

    @Transactional(readOnly = true)
    public long countPendingVisits() {
        return visitationRepository.countByStatus("PENDING");
    }
}


