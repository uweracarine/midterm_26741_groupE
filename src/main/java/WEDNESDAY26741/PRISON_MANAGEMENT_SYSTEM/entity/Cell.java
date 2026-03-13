package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

/**
 * CELL ENTITY
 * -----------
 * Requirement #5: ONE-TO-MANY relationship.
 * One Cell holds MANY Inmates. The 'mappedBy = "cell"' means
 * the Inmate.cell field owns the relationship (foreign key is in inmates
 * table).
 */
@Entity
@Table(name = "cells")
public class Cell {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Cell number is required")
    @Column(name = "cell_number", nullable = false, unique = true)
    private String cellNumber;

    @NotBlank(message = "Block is required")
    @Column(name = "block", nullable = false)
    private String block;

    @Min(value = 1, message = "Capacity must be at least 1")
    @Column(name = "capacity", nullable = false)
    private int capacity;

    @Column(name = "cell_type")
    private String cellType;

    @Column(name = "status")
    private String status = "AVAILABLE";

    /**
     * ONE-TO-MANY: This cell has a list of Inmates.
     * mappedBy = "cell" → Inmate.cell field is the owner side.
     * FetchType.LAZY → inmates NOT loaded until explicitly accessed.
     */
    @OneToMany(mappedBy = "cell", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Inmate> inmates = new ArrayList<>();

    // ============ CONSTRUCTORS ============
    public Cell() {
    }

    // ============ TRANSIENT HELPERS ============
    @Transient
    public int getCurrentOccupancy() {
        return inmates != null ? inmates.size() : 0;
    }

    @Transient
    public boolean hasAvailableSpace() {
        return getCurrentOccupancy() < capacity;
    }

    // ============ GETTERS & SETTERS ============
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCellNumber() {
        return cellNumber;
    }

    public void setCellNumber(String cellNumber) {
        this.cellNumber = cellNumber;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getCellType() {
        return cellType;
    }

    public void setCellType(String cellType) {
        this.cellType = cellType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Inmate> getInmates() {
        return inmates;
    }

    public void setInmates(List<Inmate> inmates) {
        this.inmates = inmates;
    }
}
