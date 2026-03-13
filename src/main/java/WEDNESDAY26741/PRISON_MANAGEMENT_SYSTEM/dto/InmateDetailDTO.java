package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.dto;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.*;

import java.time.LocalDate;

public class InmateDetailDTO {
    private Long id;
    private String fullName;
    private String inmateNumber;
    private String crime;
    private Integer sentenceYears;
    private LocalDate admissionDate;
    private LocalDate releaseDate;
    private String status;
    private String riskLevel;
    private String gender;
    private LocalDate dateOfBirth;
    
    // Location information with full hierarchy
    private String streetAddress;
    private String postalCode;
    private String country;
    
    // Village information
    private Long villageId;
    private String villageName;
    
    // Full administrative hierarchy
    private String administrativeCellName;
    private String sectorName;
    private String districtName;
    private String districtCode;
    private String provinceName;
    private String provinceCode;
    
    // Cell information
    private Long cellId;
    private String cellName;
    private String cellBlock;
    private Integer capacity;
    
    // Constructors
    public InmateDetailDTO() {}
    
    public InmateDetailDTO(Inmate inmate) {
        this.id = inmate.getId();
        this.fullName = inmate.getFullName();
        this.inmateNumber = inmate.getInmateNumber();
        this.crime = inmate.getCrime();
        this.sentenceYears = inmate.getSentenceYears();
        this.admissionDate = inmate.getAdmissionDate();
        this.releaseDate = inmate.getReleaseDate();
        this.status = inmate.getStatus().toString();
        this.riskLevel = inmate.getRiskLevel().toString();
        this.gender = inmate.getGender().toString();
        this.dateOfBirth = inmate.getDateOfBirth();
        
        // Location details
        if (inmate.getHomeLocation() != null) {
            Location location = inmate.getHomeLocation();
            this.streetAddress = location.getStreetAddress();
            this.postalCode = location.getPostalCode();
            this.country = location.getCountry();
            
            // Village details
            if (location.getVillage() != null) {
                Village village = location.getVillage();
                this.villageId = village.getId();
                this.villageName = village.getName();
                
                // Full administrative hierarchy
                if (village.getAdministrativeCell() != null) {
                    this.administrativeCellName = village.getAdministrativeCell().getName();
                }
                if (village.getSector() != null) {
                    this.sectorName = village.getSector().getName();
                }
                if (village.getDistrict() != null) {
                    District district = village.getDistrict();
                    this.districtName = district.getName();
                    this.districtCode = district.getCode();
                }
                if (village.getProvince() != null) {
                    Province province = village.getProvince();
                    this.provinceName = province.getName();
                    this.provinceCode = province.getCode();
                }
            }
        }
        
        // Cell details
        if (inmate.getCell() != null) {
            Cell cell = inmate.getCell();
            this.cellId = cell.getId();
            this.cellName = cell.getCellNumber();
            this.cellBlock = cell.getBlock();
            this.capacity = cell.getCapacity();
        }
    }
    
    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getInmateNumber() { return inmateNumber; }
    public void setInmateNumber(String inmateNumber) { this.inmateNumber = inmateNumber; }
    
    public String getCrime() { return crime; }
    public void setCrime(String crime) { this.crime = crime; }
    
    public Integer getSentenceYears() { return sentenceYears; }
    public void setSentenceYears(Integer sentenceYears) { this.sentenceYears = sentenceYears; }
    
    public LocalDate getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(LocalDate admissionDate) { this.admissionDate = admissionDate; }
    
    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getStreetAddress() { return streetAddress; }
    public void setStreetAddress(String streetAddress) { this.streetAddress = streetAddress; }
    
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public Long getVillageId() { return villageId; }
    public void setVillageId(Long villageId) { this.villageId = villageId; }
    
    public String getVillageName() { return villageName; }
    public void setVillageName(String villageName) { this.villageName = villageName; }
    
    public String getAdministrativeCellName() { return administrativeCellName; }
    public void setAdministrativeCellName(String administrativeCellName) { this.administrativeCellName = administrativeCellName; }
    
    public String getSectorName() { return sectorName; }
    public void setSectorName(String sectorName) { this.sectorName = sectorName; }
    
    public String getDistrictName() { return districtName; }
    public void setDistrictName(String districtName) { this.districtName = districtName; }
    
    public String getDistrictCode() { return districtCode; }
    public void setDistrictCode(String districtCode) { this.districtCode = districtCode; }
    
    public String getProvinceName() { return provinceName; }
    public void setProvinceName(String provinceName) { this.provinceName = provinceName; }
    
    public String getProvinceCode() { return provinceCode; }
    public void setProvinceCode(String provinceCode) { this.provinceCode = provinceCode; }
    
    public Long getCellId() { return cellId; }
    public void setCellId(Long cellId) { this.cellId = cellId; }
    
    public String getCellName() { return cellName; }
    public void setCellName(String cellName) { this.cellName = cellName; }
    
    public String getCellBlock() { return cellBlock; }
    public void setCellBlock(String cellBlock) { this.cellBlock = cellBlock; }
    
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
}