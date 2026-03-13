package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * ADMINISTRATIVE CELL ENTITY - Fourth level of Rwanda's administrative structure
 * Hierarchy: Province → District → Sector → Cell → Village
 * 
 * Note: This is different from the prison Cell entity which represents prison housing units.
 */
@Entity
@Table(name = "administrative_cells")
public class AdministrativeCell {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Cell name is required")
    @Column(name = "name", nullable = false)
    private String name;
    
    @NotBlank(message = "Cell code is required")
    @Column(name = "code", nullable = false, length = 10)
    private String code;
    
    // Many-to-One relationship with Sector
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sector_id", nullable = false)
    private Sector sector;
    
    // One-to-Many relationship with Villages
    @OneToMany(mappedBy = "administrativeCell", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Village> villages;
    
    // Constructors
    public AdministrativeCell() {}
    
    public AdministrativeCell(String name, String code, Sector sector) {
        this.name = name;
        this.code = code;
        this.sector = sector;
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
    
    public Sector getSector() {
        return sector;
    }
    
    public void setSector(Sector sector) {
        this.sector = sector;
    }
    
    public List<Village> getVillages() {
        return villages;
    }
    
    public void setVillages(List<Village> villages) {
        this.villages = villages;
    }
    
    @Override
    public String toString() {
        return name + " (" + code + ") - " + sector.getName() + ", " + 
               sector.getDistrict().getName() + ", " + sector.getDistrict().getProvince().getName();
    }
}