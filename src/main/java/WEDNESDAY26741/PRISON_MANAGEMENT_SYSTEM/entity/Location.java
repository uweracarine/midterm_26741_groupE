package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * LOCATION ENTITY — stores address data with Rwanda administrative hierarchy.
 * Requirement #2: Saving Location
 * Requirement #8: Province search via village
 * Requirement #6: Used in One-to-One with Inmate and Staff
 * 
 * This entity now references a Village which provides the full administrative hierarchy:
 * Village → AdministrativeCell → Sector → District → Province
 */
@Entity
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Street address is required")
    @Column(name = "street_address", nullable = false)
    private String streetAddress;

    // Many-to-One relationship with Village (lowest administrative level)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "village_id", nullable = false)
    private Village village;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "country")
    private String country = "Rwanda";

    // Constructors
    public Location() {
    }

    public Location(String streetAddress, Village village, String postalCode) {
        this.streetAddress = streetAddress;
        this.village = village;
        this.postalCode = postalCode;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public Village getVillage() {
        return village;
    }

    public void setVillage(Village village) {
        this.village = village;
    }

    // Convenience methods to access higher administrative levels through Village
    public AdministrativeCell getAdministrativeCell() {
        return village != null ? village.getAdministrativeCell() : null;
    }

    public Sector getSector() {
        return village != null ? village.getSector() : null;
    }

    public District getDistrict() {
        return village != null ? village.getDistrict() : null;
    }

    public Province getProvince() {
        return village != null ? village.getProvince() : null;
    }

    // Convenience getters that safely return names even with null checks
    public String getDistrictName() {
        District district = getDistrict();
        return district != null ? district.getName() : null;
    }

    public String getProvinceName() {
        Province province = getProvince();
        return province != null ? province.getName() : null;
    }

    public String getProvinceCode() {
        Province province = getProvince();
        return province != null ? province.getCode() : null;
    }

    public String getSectorName() {
        Sector sector = getSector();
        return sector != null ? sector.getName() : null;
    }

    public String getAdministrativeCellName() {
        AdministrativeCell cell = getAdministrativeCell();
        return cell != null ? cell.getName() : null;
    }

    public String getVillageName() {
        return village != null ? village.getName() : null;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        if (village != null) {
            StringBuilder sb = new StringBuilder(streetAddress);
            sb.append(", ").append(village.getName());
            
            if (village.getAdministrativeCell() != null) {
                AdministrativeCell cell = village.getAdministrativeCell();
                sb.append(", ").append(cell.getName());
                
                if (cell.getSector() != null) {
                    Sector sector = cell.getSector();
                    sb.append(", ").append(sector.getName());
                    
                    if (sector.getDistrict() != null) {
                        District district = sector.getDistrict();
                        sb.append(", ").append(district.getName());
                        
                        if (district.getProvince() != null) {
                            sb.append(", ").append(district.getProvince().getName());
                        }
                    }
                }
            }
            return sb.toString();
        }
        return streetAddress;
    }
}