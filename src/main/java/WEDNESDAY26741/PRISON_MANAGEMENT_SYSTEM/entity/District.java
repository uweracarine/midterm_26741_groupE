package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * DISTRICT ENTITY - Second level of Rwanda's administrative structure
 * Hierarchy: Province → District → Sector → Cell → Village
 */
@Entity
@Table(name = "districts")
public class District {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "District name is required")
    @Column(name = "name", nullable = false)
    private String name;
    
    @NotBlank(message = "District code is required")
    @Column(name = "code", nullable = false, length = 10)
    private String code;
    
    // Many-to-One relationship with Province
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "province_id", nullable = false)
    private Province province;
    
    // One-to-Many relationship with Sectors
    @OneToMany(mappedBy = "district", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Sector> sectors;
    
    // Constructors
    public District() {}
    
    public District(String name, String code, Province province) {
        this.name = name;
        this.code = code;
        this.province = province;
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
    
    public Province getProvince() {
        return province;
    }
    
    public void setProvince(Province province) {
        this.province = province;
    }
    
    public List<Sector> getSectors() {
        return sectors;
    }
    
    public void setSectors(List<Sector> sectors) {
        this.sectors = sectors;
    }
    
    @Override
    public String toString() {
        return name + " (" + code + ") - " + province.getName();
    }
}