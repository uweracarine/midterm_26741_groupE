-- =============================================
-- PRISON MANAGEMENT SYSTEM - POSTGRESQL SCHEMA
-- Rwanda Administrative Structure Implementation
-- =============================================

-- Drop existing tables if they exist (for clean setup)
DROP TABLE IF EXISTS visitation_records CASCADE;
DROP TABLE IF EXISTS staff_roles CASCADE;
DROP TABLE IF EXISTS staff CASCADE;
DROP TABLE IF EXISTS inmates CASCADE;
DROP TABLE IF EXISTS locations CASCADE;
DROP TABLE IF EXISTS villages CASCADE;
DROP TABLE IF EXISTS administrative_cells CASCADE;
DROP TABLE IF EXISTS sectors CASCADE;
DROP TABLE IF EXISTS districts CASCADE;
DROP TABLE IF EXISTS provinces CASCADE;
DROP TABLE IF EXISTS cells CASCADE;
DROP TABLE IF EXISTS roles CASCADE;

-- =============================================
-- 1. RWANDA ADMINISTRATIVE STRUCTURE TABLES
-- =============================================

-- PROVINCES (Top level)
CREATE TABLE provinces (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    code VARCHAR(10) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- DISTRICTS (Second level)
CREATE TABLE districts (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(10) NOT NULL,
    province_id BIGINT NOT NULL REFERENCES provinces(id) ON DELETE CASCADE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- SECTORS (Third level)
CREATE TABLE sectors (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(10) NOT NULL,
    district_id BIGINT NOT NULL REFERENCES districts(id) ON DELETE CASCADE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ADMINISTRATIVE CELLS (Fourth level)
CREATE TABLE administrative_cells (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(10) NOT NULL,
    sector_id BIGINT NOT NULL REFERENCES sectors(id) ON DELETE CASCADE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- VILLAGES (Fifth level - lowest administrative unit)
CREATE TABLE villages (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(10) NOT NULL,
    administrative_cell_id BIGINT NOT NULL REFERENCES administrative_cells(id) ON DELETE CASCADE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =============================================
-- 2. PRISON MANAGEMENT TABLES
-- =============================================

-- LOCATIONS (References villages for full administrative hierarchy)
CREATE TABLE locations (
    id BIGSERIAL PRIMARY KEY,
    street_address VARCHAR(255) NOT NULL,
    village_id BIGINT NOT NULL REFERENCES villages(id) ON DELETE CASCADE,
    postal_code VARCHAR(20),
    country VARCHAR(100) DEFAULT 'Rwanda',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- PRISON CELLS (Physical prison housing units)
CREATE TABLE cells (
    id BIGSERIAL PRIMARY KEY,
    cell_number VARCHAR(50) NOT NULL UNIQUE,
    block VARCHAR(100) NOT NULL,
    capacity INTEGER NOT NULL CHECK (capacity > 0),
    cell_type VARCHAR(50) DEFAULT 'SHARED',
    status VARCHAR(50) DEFAULT 'AVAILABLE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ROLES (Staff roles/permissions)
CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    description VARCHAR(255),
    permission_level INTEGER,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- INMATES
CREATE TABLE inmates (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    inmate_number VARCHAR(255) NOT NULL UNIQUE,
    crime VARCHAR(255) NOT NULL,
    sentence_years INTEGER NOT NULL CHECK (sentence_years >= 1),
    admission_date DATE,
    release_date DATE,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    risk_level VARCHAR(50) DEFAULT 'MEDIUM',
    gender VARCHAR(20),
    date_of_birth DATE,
    cell_id BIGINT REFERENCES cells(id) ON DELETE SET NULL,
    location_id BIGINT UNIQUE REFERENCES locations(id) ON DELETE CASCADE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- STAFF
CREATE TABLE staff (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    badge_number VARCHAR(255) NOT NULL UNIQUE,
    position VARCHAR(255) NOT NULL,
    phone VARCHAR(50),
    email VARCHAR(255),
    status VARCHAR(50) DEFAULT 'ACTIVE',
    department VARCHAR(255),
    location_id BIGINT UNIQUE REFERENCES locations(id) ON DELETE CASCADE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- STAFF ROLES (Many-to-Many relationship)
CREATE TABLE staff_roles (
    staff_id BIGINT NOT NULL REFERENCES staff(id) ON DELETE CASCADE,
    role_id BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
    assigned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (staff_id, role_id)
);

-- VISITATION RECORDS
CREATE TABLE visitation_records (
    id BIGSERIAL PRIMARY KEY,
    inmate_id BIGINT NOT NULL REFERENCES inmates(id) ON DELETE CASCADE,
    visitor_name VARCHAR(255) NOT NULL,
    visitor_phone VARCHAR(50),
    visitor_id_number VARCHAR(50),
    relationship_to_inmate VARCHAR(255),
    visit_date DATE NOT NULL,
    visit_time TIME,
    purpose VARCHAR(255) DEFAULT 'FAMILY',
    duration_minutes INTEGER DEFAULT 60,
    status VARCHAR(50) DEFAULT 'PENDING',
    officer_notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =============================================
-- 3. INDEXES FOR BETTER PERFORMANCE
-- =============================================

-- Administrative structure indexes
CREATE INDEX idx_districts_province ON districts(province_id);
CREATE INDEX idx_sectors_district ON sectors(district_id);
CREATE INDEX idx_admin_cells_sector ON administrative_cells(sector_id);
CREATE INDEX idx_villages_admin_cell ON villages(administrative_cell_id);

-- Prison management indexes
CREATE INDEX idx_inmates_location ON inmates(location_id);
CREATE INDEX idx_inmates_cell ON inmates(cell_id);
CREATE INDEX idx_inmates_status ON inmates(status);
CREATE INDEX idx_staff_location ON staff(location_id);
CREATE INDEX idx_visitation_inmate ON visitation_records(inmate_id);
CREATE INDEX idx_visitation_date ON visitation_records(visit_date);

-- =============================================
-- 4. CONSTRAINTS
-- =============================================

-- Ensure release date is after admission date
ALTER TABLE inmates ADD CONSTRAINT chk_release_after_admission 
CHECK (release_date IS NULL OR release_date >= admission_date);

-- Ensure visit date is not in the past (for future visits)
ALTER TABLE visitation_records ADD CONSTRAINT chk_visit_not_past 
CHECK (visit_date >= CURRENT_DATE OR status != 'APPROVED');