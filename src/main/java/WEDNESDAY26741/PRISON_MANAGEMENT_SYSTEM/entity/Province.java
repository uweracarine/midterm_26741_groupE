package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * PROVINCE ENTITY - Top level of Rwanda's administrative structure
 * Hierarchy: Province → District → Sector → Cell → Village
 */
@Entity
@Table(name = "provinces")
public class Province {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Province name is required")
    @Column(name = "name", nullable = false, unique = true)
    private String name;
    
    @NotBlank(message = "Province code is required")
    @Column(name = "code", nullable = false, unique = true, length = 10)
    private String code;
    
    // One-to-Many relationship with Districts
    @OneToMany(mappedBy = "province", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<District> districts;
    
    // Constructors
    public Province() {}
    
    public Province(String name, String code) {
        this.name = name;
        this.code = code;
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
    
    public List<District> getDistricts() {
        return districts;
    }
    
    public void setDistricts(List<District> districts) {
        this.districts = districts;
    }
    
    @Override
    public String toString() {
        return name + " (" + code + ")";
    }
}