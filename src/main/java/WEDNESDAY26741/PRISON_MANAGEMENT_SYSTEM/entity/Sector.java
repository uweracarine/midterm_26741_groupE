package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * SECTOR ENTITY - Third level of Rwanda's administrative structure
 * Hierarchy: Province → District → Sector → Cell → Village
 */
@Entity
@Table(name = "sectors")
public class Sector {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Sector name is required")
    @Column(name = "name", nullable = false)
    private String name;
    
    @NotBlank(message = "Sector code is required")
    @Column(name = "code", nullable = false, length = 10)
    private String code;
    
    // Many-to-One relationship with District
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "district_id", nullable = false)
    private District district;
    
    // One-to-Many relationship with Administrative Cells
    @OneToMany(mappedBy = "sector", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<AdministrativeCell> administrativeCells;
    
    // Constructors
    public Sector() {}
    
    public Sector(String name, String code, District district) {
        this.name = name;
        this.code = code;
        this.district = district;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public District getDistrict() {
        return district;
    }
    
    public void setDistrict(District district) {
        this.district = district;
    }
    
    public List<AdministrativeCell> getAdministrativeCells() {
        return administrativeCells;
    }
    
    public void setAdministrativeCells(List<AdministrativeCell> administrativeCells) {
        this.administrativeCells = administrativeCells;
    }
    
    @Override
    public String toString() {
        return name + " (" + code + ") - " + district.getName() + ", " + district.getProvince().getName();
    }
}