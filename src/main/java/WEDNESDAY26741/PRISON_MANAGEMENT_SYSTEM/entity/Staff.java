package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.HashSet;
import java.util.Set;

/**
 * STAFF ENTITY
 * ------------
 * Demonstrates TWO relationships:
 *
 * 1) ONE-TO-ONE with Location (Req #6):
 * Each staff member has exactly one home address.
 * CascadeType.ALL: saving Staff also saves Location (Req #2).
 *
 * 2) MANY-TO-MANY with Role (Req #4):
 * A staff can hold many roles; a role can belong to many staff.
 * Spring creates the JOIN TABLE 'staff_roles' with columns:
 * - staff_id (FK → staff)
 * - role_id (FK → roles)
 */
@Entity
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Full name is required")
    @Column(name = "full_name", nullable = false)
    private String fullName;

    @NotBlank(message = "Badge number is required")
    @Column(name = "badge_number", nullable = false, unique = true)
    private String badgeNumber;

    @NotBlank(message = "Position is required")
    @Column(name = "position", nullable = false)
    private String position;

    @Column(name = "phone")
    private String phone;

    @Column(name = "email")
    private String email;

    @Column(name = "status")
    private String status = "ACTIVE";

    @Column(name = "department")
    private String department;

    // =========================================================
    // ONE-TO-ONE with Location (Requirement #6)
    // =========================================================
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "location_id", referencedColumnName = "id")
    private Location homeLocation;

    // =========================================================
    // MANY-TO-MANY with Role (Requirement #4)
    // =========================================================
    /**
     * @JoinTable creates 'staff_roles' intermediate table:
     *            TABLE staff_roles:
     *            | staff_id | role_id |
     *
     *            FetchType.EAGER — roles are loaded together with the staff record.
     */
    @ManyToMany(fetch = FetchType.EAGER, cascade = { CascadeType.MERGE })
    @JoinTable(name = "staff_roles", joinColumns = @JoinColumn(name = "staff_id"), inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new HashSet<>();

    // ============ CONSTRUCTORS ============
    public Staff() {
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

    public String getBadgeNumber() {
        return badgeNumber;
    }

    public void setBadgeNumber(String badgeNumber) {
        this.badgeNumber = badgeNumber;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Location getHomeLocation() {
        return homeLocation;
    }

    public void setHomeLocation(Location homeLocation) {
        this.homeLocation = homeLocation;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}
