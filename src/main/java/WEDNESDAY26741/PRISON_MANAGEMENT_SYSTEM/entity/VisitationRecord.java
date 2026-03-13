package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * VISITATION RECORD ENTITY
 * ------------------------
 * MANY-TO-ONE with Inmate: one inmate can have many visitation records.
 * The foreign key 'inmate_id' is stored in this (visitation_records) table.
 *
 * This adds another One-to-Many axis to the ERD:
 * Inmate(1) → VisitationRecords(N)
 */
@Entity
@Table(name = "visitation_records")
public class VisitationRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * MANY-TO-ONE: Many visits → ONE Inmate (FK: inmate_id).
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "inmate_id", nullable = false)
    private Inmate inmate;

    @NotBlank(message = "Visitor name is required")
    @Column(name = "visitor_name", nullable = false)
    private String visitorName;

    @Column(name = "visitor_phone")
    private String visitorPhone;

    @Column(name = "visitor_id_number")
    private String visitorIdNumber;

    @Column(name = "relationship_to_inmate")
    private String relationshipToInmate;

    @Column(name = "visit_date", nullable = false)
    private LocalDate visitDate;

    @Column(name = "visit_time")
    private LocalTime visitTime;

    @Column(name = "purpose")
    private String purpose = "FAMILY";

    @Column(name = "duration_minutes")
    private int durationMinutes = 60;

    @Column(name = "status")
    private String status = "PENDING";

    @Column(name = "officer_notes", length = 500)
    private String officerNotes;

    // ============ CONSTRUCTORS ============
    public VisitationRecord() {
    }

    // ============ GETTERS & SETTERS ============
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Inmate getInmate() {
        return inmate;
    }

    public void setInmate(Inmate inmate) {
        this.inmate = inmate;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getVisitorPhone() {
        return visitorPhone;
    }

    public void setVisitorPhone(String visitorPhone) {
        this.visitorPhone = visitorPhone;
    }

    public String getVisitorIdNumber() {
        return visitorIdNumber;
    }

    public void setVisitorIdNumber(String visitorIdNumber) {
        this.visitorIdNumber = visitorIdNumber;
    }

    public String getRelationshipToInmate() {
        return relationshipToInmate;
    }

    public void setRelationshipToInmate(String relationshipToInmate) {
        this.relationshipToInmate = relationshipToInmate;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(LocalDate visitDate) {
        this.visitDate = visitDate;
    }

    public LocalTime getVisitTime() {
        return visitTime;
    }

    public void setVisitTime(LocalTime visitTime) {
        this.visitTime = visitTime;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOfficerNotes() {
        return officerNotes;
    }

    public void setOfficerNotes(String officerNotes) {
        this.officerNotes = officerNotes;
    }
}
