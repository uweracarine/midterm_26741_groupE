package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * VILLAGE ENTITY - Fifth and lowest level of Rwanda's administrative structure
 * Hierarchy: Province → District → Sector → Cell → Village
 */
@Entity
@Table(name = "villages")
public class Village {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Village name is required")
    @Column(name = "name", nullable = false)
    private String name;
    
    @NotBlank(message = "Village code is required")
    @Column(name = "code", nullable = false, length = 10)
    private String code;
    
    // Many-to-One relationship with Administrative Cell
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "administrative_cell_id", nullable = false)
    private AdministrativeCell administrativeCell;
    
    // Constructors
    public Village() {}
    
    public Village(String name, String code, AdministrativeCell administrativeCell) {
        this.name = name;
        this.code = code;
        this.administrativeCell = administrativeCell;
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
    
    public AdministrativeCell getAdministrativeCell() {
        return administrativeCell;
    }
    
    public void setAdministrativeCell(AdministrativeCell administrativeCell) {
        this.administrativeCell = administrativeCell;
    }
    
    // Convenience methods to get higher level administrative units
    public Sector getSector() {
        return administrativeCell != null ? administrativeCell.getSector() : null;
    }
    
    public District getDistrict() {
        return administrativeCell != null && administrativeCell.getSector() != null ? 
               administrativeCell.getSector().getDistrict() : null;
    }
    
    public Province getProvince() {
        return administrativeCell != null && administrativeCell.getSector() != null && 
               administrativeCell.getSector().getDistrict() != null ? 
               administrativeCell.getSector().getDistrict().getProvince() : null;
    }
    
    @Override
    public String toString() {
        if (administrativeCell == null) {
            return name + " (" + code + ") - No administrative cell assigned";
        }
        return name + " (" + code + ") - " + 
               administrativeCell.getName() + ", " + 
               (administrativeCell.getSector() != null ? administrativeCell.getSector().getName() : "No sector") + ", " +
               (administrativeCell.getSector() != null && administrativeCell.getSector().getDistrict() != null ? 
                administrativeCell.getSector().getDistrict().getName() : "No district") + ", " +
               (administrativeCell.getSector() != null && administrativeCell.getSector().getDistrict() != null && 
                administrativeCell.getSector().getDistrict().getProvince() != null ? 
                administrativeCell.getSector().getDistrict().getProvince().getName() : "No province");
    }
}