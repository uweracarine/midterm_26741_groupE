-- =============================================
-- PRISON MANAGEMENT SYSTEM - POSTGRESQL DATA
-- Rwanda Administrative Structure Population
-- =============================================

-- =============================================
-- 1. RWANDA ADMINISTRATIVE STRUCTURE DATA
-- =============================================

-- PROVINCES (5 provinces)
INSERT INTO provinces (name, code) VALUES
('Kigali City', 'KGL'),
('Northern Province', 'NORTH'),
('Southern Province', 'SOUTH'),
('Eastern Province', 'EAST'),
('Western Province', 'WEST');

-- DISTRICTS (6 districts)
INSERT INTO districts (name, code, province_id) VALUES
('Gasabo', 'GSB', 1),      -- Kigali
('Nyarugenge', 'NYG', 1),   -- Kigali
('Kicukiro', 'KCK', 1),     -- Kigali
('Musanze', 'MSN', 2),      -- Northern
('Rwamagana', 'RWM', 4),    -- Eastern
('Huye', 'HYE', 3);         -- Southern

-- SECTORS (7 sectors)
INSERT INTO sectors (name, code, district_id) VALUES
('Kimironko', 'KMK', 1),     -- Gasabo
('Nyabugogo', 'NBG', 1),     -- Gasabo
('Kimisagara', 'KMS', 2),    -- Nyarugenge
('Gikondo', 'GKD', 3),       -- Kicukiro
('Musanze Town', 'MST', 4),  -- Musanze
('Nyakizu', 'NKZ', 5),       -- Rwamagana
('Karama', 'KRM', 6);        -- Huye

-- ADMINISTRATIVE CELLS (7 cells)
INSERT INTO administrative_cells (name, code, sector_id) VALUES
('Kinyinya', 'KNY', 1),      -- Kimironko
('Gatsata', 'GTS', 2),       -- Nyabugogo
('City Center', 'CCC', 3),   -- Kimisagara
('Masaka', 'MSK', 4),        -- Gikondo
('Musanze CBD', 'MCBD', 5),  -- Musanze Town
('Kigabiro', 'KGB', 6),      -- Nyakizu
('Huye Center', 'HYC', 7);   -- Karama

-- VILLAGES (7 villages)
INSERT INTO villages (name, code, administrative_cell_id) VALUES
('Kinyinya Village', 'KNY-V', 1),
('Gatsata Village', 'GTS-V', 2),
('City Center Village', 'CCC-V', 3),
('Masaka Village', 'MSK-V', 4),
('Musanze Village', 'MSN-V', 5),
('Kigabiro Village', 'KGB-V', 6),
('Huye Village', 'HYE-V', 7);

-- =============================================
-- 2. PRISON MANAGEMENT DATA
-- =============================================

-- PRISON CELLS
INSERT INTO cells (cell_number, block, capacity, cell_type, status) VALUES
('A-101', 'Block A - Maximum Security', 2, 'SHARED', 'OCCUPIED'),
('A-102', 'Block A - Maximum Security', 2, 'SHARED', 'OCCUPIED'),
('B-201', 'Block B - Medium Security', 4, 'SHARED', 'AVAILABLE'),
('C-301', 'Block C - Minimum Security', 6, 'SHARED', 'OCCUPIED'),
('D-401', 'Block D - Isolation', 1, 'ISOLATION', 'AVAILABLE'),
('B-202', 'Block B - Medium Security', 1, 'SINGLE', 'AVAILABLE');

-- ROLES
INSERT INTO roles (name, description, permission_level) VALUES
('WARDEN', 'Prison Warden — highest authority', 5),
('GUARD', 'Security guard — patrols and controls inmates', 3),
('NURSE', 'Medical staff — provides healthcare', 3),
('ADMINISTRATOR', 'Handles records and administration', 4),
('COUNSELOR', 'Rehabilitation counselor', 2);

-- =============================================
-- 3. LOCATIONS (All referencing villages)
-- =============================================

-- Inmate locations
INSERT INTO locations (street_address, village_id, postal_code) VALUES
('12 KG Avenue', 1, '00000'),  -- Kinyinya Village
('15 KN Street', 2, '00000'),  -- Gatsata Village
('88 KK Road', 3, '00000'),    -- City Center Village
('22 MS Road', 4, '00000'),    -- Masaka Village
('7 HY Street', 7, '00000'),   -- Huye Village
('31 MU Boulevard', 5, '00000'); -- Musanze Village

-- Staff locations
INSERT INTO locations (street_address, village_id, postal_code) VALUES
('5 Executive Drive', 1, '00000'),   -- Kinyinya Village
('78 Bugesera Avenue', 6, '00000'),  -- Kigabiro Village
('14 Rusizi Road', 5, '00000'),      -- Musanze Village
('55 Muhanga Street', 7, '00000'),   -- Huye Village
('19 Arcadia Street', 6, '00000');   -- Kigabiro Village

-- =============================================
-- 4. INMATES
-- =============================================

INSERT INTO inmates (full_name, inmate_number, crime, sentence_years, admission_date, release_date, status, risk_level, gender, date_of_birth, cell_id, location_id) VALUES
('Jean Pierre Uwimana', 'PMS-2024-001', 'Armed Robbery', 12, '2022-03-15', '2034-03-15', 'ACTIVE', 'HIGH', 'MALE', '1990-07-20', 1, 1),
('Emmanuel Niyonzima', 'PMS-2024-002', 'Drug Trafficking', 8, '2023-01-10', '2031-01-10', 'ACTIVE', 'MEDIUM', 'MALE', '1988-04-05', 1, 2),
('Marie Mukarwego', 'PMS-2024-003', 'Fraud and Corruption', 5, '2023-06-22', '2028-06-22', 'ACTIVE', 'LOW', 'FEMALE', '1985-11-30', 3, 3),
('Patrick Mugisha', 'PMS-2024-004', 'Murder', 25, '2019-09-03', '2044-09-03', 'ACTIVE', 'MAXIMUM', 'MALE', '1975-02-14', 2, 4),
('Olivier Tuyishime', 'PMS-2024-005', 'Assault GBH', 3, '2024-01-05', '2027-01-05', 'ACTIVE', 'MEDIUM', 'MALE', '1999-08-12', 3, 5),
('Christine Ingabire', 'PMS-2023-006', 'Theft', 2, '2023-03-20', '2025-03-20', 'RELEASED', 'LOW', 'FEMALE', '1997-05-18', NULL, 6);

-- =============================================
-- 5. STAFF
-- =============================================

INSERT INTO staff (full_name, badge_number, position, phone, email, status, department, location_id) VALUES
('Colonel James Mokoena', 'STF-001', 'Chief Warden', '011-555-0101', 'j.mokoena@prison.gov.rw', 'ACTIVE', 'SECURITY', 7),
('Sergeant Lungelo Zulu', 'STF-002', 'Senior Guard', '011-555-0102', 'l.zulu@prison.gov.rw', 'ACTIVE', 'SECURITY', 8),
('Nurse Priya Naidoo', 'STF-003', 'Prison Nurse', '031-555-0201', 'p.naidoo@prison.gov.rw', 'ACTIVE', 'MEDICAL', 9),
('Officer Sarah Botha', 'STF-004', 'Records Administrator', '021-555-0301', 's.botha@prison.gov.rw', 'ACTIVE', 'ADMINISTRATION', 10),
('Dr. Andile Sithole', 'STF-005', 'Rehabilitation Counselor', '012-555-0401', 'a.sithole@prison.gov.rw', 'ACTIVE', 'REHABILITATION', 11);

-- =============================================
-- 6. STAFF ROLES ASSIGNMENTS
-- =============================================

-- Chief Warden gets WARDEN and ADMINISTRATOR roles
INSERT INTO staff_roles (staff_id, role_id) VALUES (1, 1), (1, 4);

-- Senior Guard gets GUARD role
INSERT INTO staff_roles (staff_id, role_id) VALUES (2, 2);

-- Nurse gets NURSE and COUNSELOR roles
INSERT INTO staff_roles (staff_id, role_id) VALUES (3, 3), (3, 5);

-- Records Administrator gets ADMINISTRATOR role
INSERT INTO staff_roles (staff_id, role_id) VALUES (4, 4);

-- Rehabilitation Counselor gets COUNSELOR and ADMINISTRATOR roles
INSERT INTO staff_roles (staff_id, role_id) VALUES (5, 5), (5, 4);

-- =============================================
-- 7. VISITATION RECORDS
-- =============================================

INSERT INTO visitation_records (inmate_id, visitor_name, visitor_phone, visitor_id_number, relationship_to_inmate, visit_date, visit_time, purpose, duration_minutes, status) VALUES
(1, 'Zanele Uwimana', '078-111-2233', '199001015532085', 'Wife', '2026-03-15', '10:00:00', 'FAMILY', 60, 'APPROVED'),
(1, 'Adv. Michael Peters', '011-444-5566', '197506245023086', 'Lawyer', '2026-03-20', '14:00:00', 'LEGAL', 120, 'PENDING'),
(2, 'Bongani Niyonzima', '078-222-3344', '198802158834087', 'Brother', '2026-03-12', '11:00:00', 'FAMILY', 60, 'APPROVED'),
(3, 'Pastor Samuel Moyo', '074-333-4455', '198011229945088', 'Religious Leader', '2026-03-18', '09:00:00', 'RELIGIOUS', 45, 'PENDING');

-- =============================================
-- 8. VERIFICATION QUERIES
-- =============================================

-- Count all records to verify data loading
SELECT 
    'Provinces' as entity, COUNT(*) as count FROM provinces
UNION ALL
SELECT 'Districts', COUNT(*) FROM districts
UNION ALL
SELECT 'Sectors', COUNT(*) FROM sectors
UNION ALL
SELECT 'Administrative Cells', COUNT(*) FROM administrative_cells
UNION ALL
SELECT 'Villages', COUNT(*) FROM villages
UNION ALL
SELECT 'Prison Cells', COUNT(*) FROM cells
UNION ALL
SELECT 'Roles', COUNT(*) FROM roles
UNION ALL
SELECT 'Locations', COUNT(*) FROM locations
UNION ALL
SELECT 'Inmates', COUNT(*) FROM inmates
UNION ALL
SELECT 'Staff', COUNT(*) FROM staff
UNION ALL
SELECT 'Staff Roles', COUNT(*) FROM staff_roles
UNION ALL
SELECT 'Visitations', COUNT(*) FROM visitation_records;

-- Show complete administrative hierarchy
SELECT 
    p.name as province,
    d.name as district,
    s.name as sector,
    ac.name as administrative_cell,
    v.name as village
FROM provinces p
JOIN districts d ON p.id = d.province_id
JOIN sectors s ON d.id = s.district_id
JOIN administrative_cells ac ON s.id = ac.sector_id
JOIN villages v ON ac.id = v.administrative_cell_id
ORDER BY p.name, d.name, s.name, ac.name, v.name;