package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

/**
 * INMATE ENTITY
 * -------------
 * Demonstrates:
 * - ONE-TO-ONE with Location (Req #6): each inmate has exactly one home
 * address.
 * CascadeType.ALL: saving an Inmate automatically saves the Location (Req #2).
 * - MANY-TO-ONE with Cell (Req #5): many inmates share one cell.
 * The cell_id foreign key lives in THIS (inmates) table.
 */
@Entity
@Table(name = "inmates")
public class Inmate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Full name is required")
    @Column(name = "full_name", nullable = false)
    private String fullName;

    /**
     * Unique inmate number — used in existsBy() check (Req #7).
     */
    @NotBlank(message = "Inmate number is required")
    @Column(name = "inmate_number", nullable = false, unique = true)
    private String inmateNumber;

    @NotBlank(message = "Crime description is required")
    @Column(name = "crime", nullable = false)
    private String crime;

    @Min(value = 1, message = "Sentence must be at least 1 year")
    @Column(name = "sentence_years", nullable = false)
    private int sentenceYears;

    @Column(name = "admission_date")
    private LocalDate admissionDate;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(name = "status")
    private String status = "ACTIVE";

    @Column(name = "risk_level")
    private String riskLevel = "MEDIUM";

    @Column(name = "gender")
    private String gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    // =========================================================
    // ONE-TO-ONE with Location (Requirement #6 & #2)
    // =========================================================
    /**
     * CascadeType.ALL: when this Inmate is saved, the Location is also saved.
     * JoinColumn: creates 'location_id' FK column in inmates table.
     */
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "location_id", referencedColumnName = "id")
    private Location homeLocation;

    // =========================================================
    // MANY-TO-ONE with Cell (Requirement #5 — owner side)
    // =========================================================
    /**
     * Many inmates → one cell. FK 'cell_id' stored in inmates table.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cell_id")
    private Cell cell;

    // ============ CONSTRUCTORS ============
    public Inmate() {
    }

    // ============ GETTERS & SETTERS ============
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getInmateNumber() {
        return inmateNumber;
    }

    public void setInmateNumber(String inmateNumber) {
        this.inmateNumber = inmateNumber;
    }

    public String getCrime() {
        return crime;
    }

    public void setCrime(String crime) {
        this.crime = crime;
    }

    public int getSentenceYears() {
        return sentenceYears;
    }

    public void setSentenceYears(int sentenceYears) {
        this.sentenceYears = sentenceYears;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Location getHomeLocation() {
        return homeLocation;
    }

    public void setHomeLocation(Location homeLocation) {
        this.homeLocation = homeLocation;
    }

    public Cell getCell() {
        return cell;
    }

    public void setCell(Cell cell) {
        this.cell = cell;
    }
}
