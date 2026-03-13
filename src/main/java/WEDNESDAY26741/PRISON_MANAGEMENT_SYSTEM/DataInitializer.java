package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.*;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * DATA INITIALIZER — seeds the database with realistic Rwandan prison
 * data.
 * Demonstrates ALL relationships:
 * - One-to-One: Inmate/Staff → Location
 * - One-to-Many: Cell → Inmates, Inmate → VisitationRecords
 * - Many-to-Many: Staff ↔ Roles
 */
@Component
public class DataInitializer implements CommandLineRunner {

        private final CellRepository cellRepository;
        private final RoleRepository roleRepository;
        private final InmateRepository inmateRepository;
        private final StaffRepository staffRepository;
        private final VisitationRecordRepository visitationRepository;
        
        // Rwanda administrative structure repositories
        private final ProvinceRepository provinceRepository;
        private final DistrictRepository districtRepository;
        private final SectorRepository sectorRepository;
        private final AdministrativeCellRepository administrativeCellRepository;
        private final VillageRepository villageRepository;

        public DataInitializer(CellRepository cellRepository,
                        RoleRepository roleRepository,
                        InmateRepository inmateRepository,
                        StaffRepository staffRepository,
                        VisitationRecordRepository visitationRepository,
                        ProvinceRepository provinceRepository,
                        DistrictRepository districtRepository,
                        SectorRepository sectorRepository,
                        AdministrativeCellRepository administrativeCellRepository,
                        VillageRepository villageRepository) {
                this.cellRepository = cellRepository;
                this.roleRepository = roleRepository;
                this.inmateRepository = inmateRepository;
                this.staffRepository = staffRepository;
                this.visitationRepository = visitationRepository;
                this.provinceRepository = provinceRepository;
                this.districtRepository = districtRepository;
                this.sectorRepository = sectorRepository;
                this.administrativeCellRepository = administrativeCellRepository;
                this.villageRepository = villageRepository;
        }

        @Override
        public void run(String... args) {
                if (inmateRepository.count() > 0)
                        return; // Skip if already seeded

                // =====================================================
                // 0. RWANDA ADMINISTRATIVE STRUCTURE
                // =====================================================
                System.out.println("Loading Rwanda administrative structure...");
                
                // PROVINCES
                Province kigali = new Province("Kigali City", "KGL");
                kigali = provinceRepository.save(kigali);
                
                Province northern = new Province("Northern Province", "NORTH");
                northern = provinceRepository.save(northern);
                
                Province southern = new Province("Southern Province", "SOUTH");
                southern = provinceRepository.save(southern);
                
                Province eastern = new Province("Eastern Province", "EAST");
                eastern = provinceRepository.save(eastern);
                
                Province western = new Province("Western Province", "WEST");
                western = provinceRepository.save(western);
                
                // DISTRICTS
                District gasabo = new District("Gasabo", "GSB", kigali);
                gasabo = districtRepository.save(gasabo);
                
                District nyarugenge = new District("Nyarugenge", "NYG", kigali);
                nyarugenge = districtRepository.save(nyarugenge);
                
                District kicukiro = new District("Kicukiro", "KCK", kigali);
                kicukiro = districtRepository.save(kicukiro);
                
                District gisenyi = new District("Gisenyi", "GSY", northern);
                gisenyi = districtRepository.save(gisenyi);
                
                District rwamagana = new District("Rwamagana", "RWM", eastern);
                rwamagana = districtRepository.save(rwamagana);
                
                District huye = new District("Huye", "HYE", southern);
                huye = districtRepository.save(huye);
                
                // SECTORS
                Sector kimironko = new Sector("Kimironko", "KMK", gasabo);
                kimironko = sectorRepository.save(kimironko);
                
                Sector nyabugogo = new Sector("Nyabugogo", "NBG", gasabo);
                nyabugogo = sectorRepository.save(nyabugogo);
                
                Sector kimisagara = new Sector("Kimisagara", "KMS", nyarugenge);
                kimisagara = sectorRepository.save(kimisagara);
                
                Sector gikondo = new Sector("Gikondo", "GKD", kicukiro);
                gikondo = sectorRepository.save(gikondo);
                
                Sector rwumba = new Sector("Rwumba", "RWB", gisenyi);
                rwumba = sectorRepository.save(rwumba);
                
                Sector nyakizu = new Sector("Nyakizu", "NKZ", rwamagana);
                nyakizu = sectorRepository.save(nyakizu);
                
                Sector karama = new Sector("Karama", "KRM", huye);
                karama = sectorRepository.save(karama);
                
                // ADMINISTRATIVE CELLS
                AdministrativeCell kinyinya = new AdministrativeCell("Kinyinya", "KNY", kimironko);
                kinyinya = administrativeCellRepository.save(kinyinya);
                
                AdministrativeCell gatsata = new AdministrativeCell("Gatsata", "GTS", nyabugogo);
                gatsata = administrativeCellRepository.save(gatsata);
                
                AdministrativeCell kigaliCityCenter = new AdministrativeCell("Kigali City Center", "KCC", kimisagara);
                kigaliCityCenter = administrativeCellRepository.save(kigaliCityCenter);
                
                AdministrativeCell masaka = new AdministrativeCell("Masaka", "MSK", gikondo);
                masaka = administrativeCellRepository.save(masaka);
                
                AdministrativeCell gisenyiTown = new AdministrativeCell("Gisenyi Town", "GST", rwumba);
                gisenyiTown = administrativeCellRepository.save(gisenyiTown);
                
                AdministrativeCell kigabiro = new AdministrativeCell("Kigabiro", "KGB", nyakizu);
                kigabiro = administrativeCellRepository.save(kigabiro);
                
                AdministrativeCell huyeCenter = new AdministrativeCell("Huye Center", "HYC", karama);
                huyeCenter = administrativeCellRepository.save(huyeCenter);
                
                // VILLAGES
                Village kinyinyaVillage = new Village("Kinyinya Village", "KNY-V", kinyinya);
                kinyinyaVillage = villageRepository.save(kinyinyaVillage);
                
                Village gatsataVillage = new Village("Gatsata Village", "GTS-V", gatsata);
                gatsataVillage = villageRepository.save(gatsataVillage);
                
                Village cityCenterVillage = new Village("City Center Village", "CCC-V", kigaliCityCenter);
                cityCenterVillage = villageRepository.save(cityCenterVillage);
                
                Village masakaVillage = new Village("Masaka Village", "MSK-V", masaka);
                masakaVillage = villageRepository.save(masakaVillage);
                
                Village gisenyiVillage = new Village("Gisenyi Village", "GSY-V", gisenyiTown);
                gisenyiVillage = villageRepository.save(gisenyiVillage);
                
                Village kigabiroVillage = new Village("Kigabiro Village", "KGB-V", kigabiro);
                kigabiroVillage = villageRepository.save(kigabiroVillage);
                
                Village huyeVillage = new Village("Huye Village", "HYE-V", huyeCenter);
                huyeVillage = villageRepository.save(huyeVillage);
                
                System.out.println("Rwanda administrative structure loaded:");
                System.out.println("  Provinces: " + provinceRepository.count());
                System.out.println("  Districts: " + districtRepository.count());
                System.out.println("  Sectors: " + sectorRepository.count());
                System.out.println("  Administrative Cells: " + administrativeCellRepository.count());
                System.out.println("  Villages: " + villageRepository.count());
                
                // =====================================================
                // 1. PRISON CELLS (One-to-Many parent)
                // =====================================================
                Cell cellA1 = new Cell();
                cellA1.setCellNumber("A-101");
                cellA1.setBlock("Block A - Maximum Security");
                cellA1.setCapacity(2);
                cellA1.setCellType("SHARED");
                cellA1.setStatus("OCCUPIED");
                cellA1 = cellRepository.save(cellA1);

                Cell cellA2 = new Cell();
                cellA2.setCellNumber("A-102");
                cellA2.setBlock("Block A - Maximum Security");
                cellA2.setCapacity(2);
                cellA2.setCellType("SHARED");
                cellA2.setStatus("OCCUPIED");
                cellA2 = cellRepository.save(cellA2);

                Cell cellB1 = new Cell();
                cellB1.setCellNumber("B-201");
                cellB1.setBlock("Block B - Medium Security");
                cellB1.setCapacity(4);
                cellB1.setCellType("SHARED");
                cellB1.setStatus("AVAILABLE");
                cellB1 = cellRepository.save(cellB1);

                Cell cellC1 = new Cell();
                cellC1.setCellNumber("C-301");
                cellC1.setBlock("Block C - Minimum Security");
                cellC1.setCapacity(6);
                cellC1.setCellType("SHARED");
                cellC1.setStatus("OCCUPIED");
                cellC1 = cellRepository.save(cellC1);

                Cell cellD1 = new Cell();
                cellD1.setCellNumber("D-401");
                cellD1.setBlock("Block D - Isolation");
                cellD1.setCapacity(1);
                cellD1.setCellType("ISOLATION");
                cellD1.setStatus("AVAILABLE");
                cellRepository.save(cellD1);

                Cell cellB2 = new Cell();
                cellB2.setCellNumber("B-202");
                cellB2.setBlock("Block B - Medium Security");
                cellB2.setCapacity(1);
                cellB2.setCellType("SINGLE");
                cellB2.setStatus("AVAILABLE");
                cellRepository.save(cellB2);

                // =====================================================
                // 2. ROLES (Many-to-Many partner)
                // =====================================================
                Role wardenRole = new Role("WARDEN", "Prison Warden — highest authority", 5);
                wardenRole = roleRepository.save(wardenRole);

                Role guardRole = new Role("GUARD", "Security guard — patrols and controls inmates", 3);
                guardRole = roleRepository.save(guardRole);

                Role nurseRole = new Role("NURSE", "Medical staff — provides healthcare", 3);
                nurseRole = roleRepository.save(nurseRole);

                Role adminRole = new Role("ADMINISTRATOR", "Handles records and administration", 4);
                adminRole = roleRepository.save(adminRole);

                Role counselorRole = new Role("COUNSELOR", "Rehabilitation counselor", 2);
                counselorRole = roleRepository.save(counselorRole);

                // =====================================================
                // 3. INMATES (One-to-One with Location referencing Village, Many-to-One with Cell)
                // =====================================================
                Inmate i1 = new Inmate();
                i1.setFullName("Jean Pierre Uwimana");
                i1.setInmateNumber("PMS-2024-001");
                i1.setCrime("Armed Robbery");
                i1.setSentenceYears(12);
                i1.setAdmissionDate(LocalDate.of(2022, 3, 15));
                i1.setReleaseDate(LocalDate.of(2034, 3, 15));
                i1.setStatus("ACTIVE");
                i1.setRiskLevel("HIGH");
                i1.setGender("MALE");
                i1.setDateOfBirth(LocalDate.of(1990, 7, 20));
                i1.setCell(cellA1);
                Location loc1 = new Location("12 KG Ave", kinyinyaVillage, "0000");
                i1.setHomeLocation(loc1);
                i1 = inmateRepository.save(i1);

                Inmate i2 = new Inmate();
                i2.setFullName("Emmanuel Niyonzima");
                i2.setInmateNumber("PMS-2024-002");
                i2.setCrime("Drug Trafficking");
                i2.setSentenceYears(8);
                i2.setAdmissionDate(LocalDate.of(2023, 1, 10));
                i2.setReleaseDate(LocalDate.of(2031, 1, 10));
                i2.setStatus("ACTIVE");
                i2.setRiskLevel("MEDIUM");
                i2.setGender("MALE");
                i2.setDateOfBirth(LocalDate.of(1988, 4, 5));
                i2.setCell(cellA1);
                Location loc2 = new Location("15 KN St", gatsataVillage, "0000");
                i2.setHomeLocation(loc2);
                i2 = inmateRepository.save(i2);

                Inmate i3 = new Inmate();
                i3.setFullName("Marie Mukarwego");
                i3.setInmateNumber("PMS-2024-003");
                i3.setCrime("Fraud and Corruption");
                i3.setSentenceYears(5);
                i3.setAdmissionDate(LocalDate.of(2023, 6, 22));
                i3.setReleaseDate(LocalDate.of(2028, 6, 22));
                i3.setStatus("ACTIVE");
                i3.setRiskLevel("LOW");
                i3.setGender("FEMALE");
                i3.setDateOfBirth(LocalDate.of(1985, 11, 30));
                i3.setCell(cellC1);
                Location loc3 = new Location("88 KK Rd", cityCenterVillage, "0000");
                i3.setHomeLocation(loc3);
                inmateRepository.save(i3);

                Inmate i4 = new Inmate();
                i4.setFullName("Pieter van der Merwe");
                i4.setInmateNumber("PMS-2024-004");
                i4.setCrime("Murder");
                i4.setSentenceYears(25);
                i4.setAdmissionDate(LocalDate.of(2019, 9, 3));
                i4.setReleaseDate(LocalDate.of(2044, 9, 3));
                i4.setStatus("ACTIVE");
                i4.setRiskLevel("MAXIMUM");
                i4.setGender("MALE");
                i4.setDateOfBirth(LocalDate.of(1975, 2, 14));
                i4.setCell(cellA2);
                i4.setHomeLocation(new Location("22 RN Rd", masakaVillage, "0000"));
                inmateRepository.save(i4);

                Inmate i5 = new Inmate();
                i5.setFullName("Ayanda Cele");
                i5.setInmateNumber("PMS-2024-005");
                i5.setCrime("Assault GBH");
                i5.setSentenceYears(3);
                i5.setAdmissionDate(LocalDate.of(2024, 1, 5));
                i5.setReleaseDate(LocalDate.of(2027, 1, 5));
                i5.setStatus("ACTIVE");
                i5.setRiskLevel("MEDIUM");
                i5.setGender("MALE");
                i5.setDateOfBirth(LocalDate.of(1999, 8, 12));
                i5.setCell(cellC1);
                i5.setHomeLocation(new Location("7 Huye St", huyeVillage, "0000"));
                inmateRepository.save(i5);

                Inmate i6 = new Inmate();
                i6.setFullName("Lerato Molefe");
                i6.setInmateNumber("PMS-2023-006");
                i6.setCrime("Theft");
                i6.setSentenceYears(2);
                i6.setAdmissionDate(LocalDate.of(2023, 3, 20));
                i6.setReleaseDate(LocalDate.of(2025, 3, 20));
                i6.setStatus("RELEASED");
                i6.setRiskLevel("LOW");
                i6.setGender("FEMALE");
                i6.setDateOfBirth(LocalDate.of(1997, 5, 18));
                i6.setHomeLocation(new Location("31 Rubavu Rd", gisenyiVillage, "0000"));
                inmateRepository.save(i6);

                // =====================================================
                // 4. STAFF (One-to-One with Location, Many-to-Many with Roles)
                // =====================================================
                Staff s1 = new Staff();
                s1.setFullName("Colonel James Mokoena");
                s1.setBadgeNumber("STF-001");
                s1.setPosition("Chief Warden");
                s1.setPhone("011-555-0101");
                s1.setEmail("j.mokoena@prison.gov.za");
                s1.setStatus("ACTIVE");
                s1.setDepartment("SECURITY");
                s1.setHomeLocation(new Location("5 Executive Drive", kinyinyaVillage, "0000"));
                Set<Role> s1Roles = new HashSet<>();
                s1Roles.add(wardenRole);
                s1Roles.add(adminRole);
                s1.setRoles(s1Roles);
                staffRepository.save(s1);

                Staff s2 = new Staff();
                s2.setFullName("Sergeant Lungelo Zulu");
                s2.setBadgeNumber("STF-002");
                s2.setPosition("Senior Guard");
                s2.setPhone("011-555-0102");
                s2.setEmail("l.zulu@prison.gov.za");
                s2.setStatus("ACTIVE");
                s2.setDepartment("SECURITY");
                s2.setHomeLocation(new Location("78 Bugesera Ave", kigabiroVillage, "0000"));
                Set<Role> s2Roles = new HashSet<>();
                s2Roles.add(guardRole);
                s2.setRoles(s2Roles);
                staffRepository.save(s2);

                Staff s3 = new Staff();
                s3.setFullName("Nurse Priya Naidoo");
                s3.setBadgeNumber("STF-003");
                s3.setPosition("Prison Nurse");
                s3.setPhone("031-555-0201");
                s3.setEmail("p.naidoo@prison.gov.za");
                s3.setStatus("ACTIVE");
                s3.setDepartment("MEDICAL");
                s3.setHomeLocation(new Location("14 Rusizi Road", gisenyiVillage, "0000"));
                Set<Role> s3Roles = new HashSet<>();
                s3Roles.add(nurseRole);
                s3Roles.add(counselorRole);
                s3.setRoles(s3Roles);
                staffRepository.save(s3);

                Staff s4 = new Staff();
                s4.setFullName("Officer Sarah Botha");
                s4.setBadgeNumber("STF-004");
                s4.setPosition("Records Administrator");
                s4.setPhone("021-555-0301");
                s4.setEmail("s.botha@prison.gov.za");
                s4.setStatus("ACTIVE");
                s4.setDepartment("ADMINISTRATION");
                s4.setHomeLocation(new Location("55 Muhanga Street", huyeVillage, "0000"));
                Set<Role> s4Roles = new HashSet<>();
                s4Roles.add(adminRole);
                s4.setRoles(s4Roles);
                staffRepository.save(s4);

                Staff s5 = new Staff();
                s5.setFullName("Dr. Andile Sithole");
                s5.setBadgeNumber("STF-005");
                s5.setPosition("Rehabilitation Counselor");
                s5.setPhone("012-555-0401");
                s5.setEmail("a.sithole@prison.gov.za");
                s5.setStatus("ACTIVE");
                s5.setDepartment("REHABILITATION");
                s5.setHomeLocation(new Location("19 Gicumbi Street", kigabiroVillage, "0000"));
                Set<Role> s5Roles = new HashSet<>();
                s5Roles.add(counselorRole);
                s5Roles.add(adminRole);
                s5.setRoles(s5Roles);
                staffRepository.save(s5);

                // =====================================================
                // 5. VISITATION RECORDS (Many-to-One with Inmate)
                // =====================================================
                VisitationRecord v1 = new VisitationRecord();
                v1.setInmate(i1);
                v1.setVisitorName("Zanele Nkosi");
                v1.setVisitorPhone("082-111-2233");
                v1.setVisitorIdNumber("9001015532085");
                v1.setRelationshipToInmate("Wife");
                v1.setVisitDate(LocalDate.of(2026, 3, 10));
                v1.setPurpose("FAMILY");
                v1.setDurationMinutes(60);
                v1.setStatus("APPROVED");
                visitationRepository.save(v1);

                VisitationRecord v2 = new VisitationRecord();
                v2.setInmate(i1);
                v2.setVisitorName("Adv. Michael Peters");
                v2.setVisitorPhone("011-444-5566");
                v2.setVisitorIdNumber("7506245023086");
                v2.setRelationshipToInmate("Lawyer");
                v2.setVisitDate(LocalDate.of(2026, 3, 15));
                v2.setPurpose("LEGAL");
                v2.setDurationMinutes(120);
                v2.setStatus("PENDING");
                visitationRepository.save(v2);

                VisitationRecord v3 = new VisitationRecord();
                v3.setInmate(i2);
                v3.setVisitorName("Bongani Dlamini");
                v3.setVisitorPhone("083-222-3344");
                v3.setRelationshipToInmate("Brother");
                v3.setVisitDate(LocalDate.of(2026, 3, 8));
                v3.setPurpose("FAMILY");
                v3.setDurationMinutes(60);
                v3.setStatus("APPROVED");
                visitationRepository.save(v3);

                VisitationRecord v4 = new VisitationRecord();
                v4.setInmate(i3);
                v4.setVisitorName("Pastor Samuel Moyo");
                v4.setVisitorPhone("074-333-4455");
                v4.setRelationshipToInmate("Religious Leader");
                v4.setVisitDate(LocalDate.of(2026, 3, 12));
                v4.setPurpose("RELIGIOUS");
                v4.setDurationMinutes(45);
                v4.setStatus("PENDING");
                visitationRepository.save(v4);

                System.out.println("\n========================================");
                System.out.println("  PRISON MANAGEMENT SYSTEM — DATA LOADED");
                System.out.println("  Rwanda Admin Structure:");
                System.out.println("    Provinces:       " + provinceRepository.count());
                System.out.println("    Districts:       " + districtRepository.count());
                System.out.println("    Sectors:         " + sectorRepository.count());
                System.out.println("    Administrative Cells: " + administrativeCellRepository.count());
                System.out.println("    Villages:        " + villageRepository.count());
                System.out.println("  Prison Data:");
                System.out.println("    Prison Cells:    " + cellRepository.count());
                System.out.println("    Roles:           " + roleRepository.count());
                System.out.println("    Inmates:         " + inmateRepository.count());
                System.out.println("    Staff:           " + staffRepository.count());
                System.out.println("    Visitations:     " + visitationRepository.count());
                System.out.println("  Login: admin / admin123  OR  officer / officer123");
                System.out.println("  URL:   http://localhost:8080");
                System.out.println("========================================\n");
        }
}
