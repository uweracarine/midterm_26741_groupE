package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Cell;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository.CellRepository;
import org.springframework.data.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CellService {

    @Autowired
    private CellRepository cellRepository;

    public Cell save(Cell cell) {
        if (cellRepository.existsByCellNumber(cell.getCellNumber())) {
            throw new IllegalStateException(
                "Cell '" + cell.getCellNumber() + "' already exists!"
            );
        }
        return cellRepository.save(cell);
    }

    public Cell update(Cell cell) {
        return cellRepository.save(cell);
    }

    @Transactional(readOnly = true)
    public Optional<Cell> findById(Long id) {
        return cellRepository.findById(id);
    }

    /**
     * Requirement #3: Paginated & sorted list of cells.
     */
    @Transactional(readOnly = true)
    public Page<Cell> findAllPaginated(int page, int size, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return cellRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public List<Cell> findAll() {
        return cellRepository.findAll(Sort.by("cellNumber").ascending());
    }

    public void deleteById(Long id) {
        cellRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long countAll() {
        return cellRepository.count();
    }

    @Transactional(readOnly = true)
    public long countAvailableCells() {
        return cellRepository.countByStatus("AVAILABLE");
    }
}


