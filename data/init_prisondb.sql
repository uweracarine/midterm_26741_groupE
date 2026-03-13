-- init_prisondb.sql
-- Creates schema and inserts seed data for the Prison Management System

-- TABLES ------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS locations (
    id          BIGSERIAL PRIMARY KEY,
    street_address VARCHAR(255) NOT NULL,
    city           VARCHAR(255) NOT NULL,
    province_name  VARCHAR(255) NOT NULL,
    province_code  VARCHAR(5)   NOT NULL,
    postal_code    VARCHAR(255),
    country        VARCHAR(255) DEFAULT 'South Africa'
);

CREATE TABLE IF NOT EXISTS cells (
    id          BIGSERIAL PRIMARY KEY,
    cell_number VARCHAR(255) NOT NULL UNIQUE,
    block       VARCHAR(255) NOT NULL,
    capacity    INTEGER NOT NULL,
    cell_type   VARCHAR(255),
    status      VARCHAR(255) DEFAULT 'AVAILABLE'
);

CREATE TABLE IF NOT EXISTS inmates (
    id            BIGSERIAL PRIMARY KEY,
    full_name     VARCHAR(255) NOT NULL,
    inmate_number VARCHAR(255) NOT NULL UNIQUE,
    crime         VARCHAR(255) NOT NULL,
    sentence_years INTEGER NOT NULL,
    admission_date DATE,
    release_date   DATE,
    status         VARCHAR(255) DEFAULT 'ACTIVE',
    risk_level     VARCHAR(255) DEFAULT 'MEDIUM',
    gender         VARCHAR(50),
    date_of_birth  DATE,
    location_id    BIGINT REFERENCES locations(id),
    cell_id        BIGINT REFERENCES cells(id)
);

CREATE TABLE IF NOT EXISTS roles (
    id               BIGSERIAL PRIMARY KEY,
    name             VARCHAR(255) NOT NULL UNIQUE,
    description      VARCHAR(255),
    permission_level INTEGER
);

CREATE TABLE IF NOT EXISTS staff (
    id           BIGSERIAL PRIMARY KEY,
    full_name    VARCHAR(255) NOT NULL,
    badge_number VARCHAR(255) NOT NULL UNIQUE,
    position     VARCHAR(255) NOT NULL,
    phone        VARCHAR(255),
    email        VARCHAR(255),
    status       VARCHAR(255) DEFAULT 'ACTIVE',
    department   VARCHAR(255),
    location_id  BIGINT REFERENCES locations(id)
);

CREATE TABLE IF NOT EXISTS staff_roles (
    staff_id BIGINT NOT NULL REFERENCES staff(id) ON DELETE CASCADE,
    role_id  BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
    PRIMARY KEY (staff_id, role_id)
);

CREATE TABLE IF NOT EXISTS visitation_records (
    id                   BIGSERIAL PRIMARY KEY,
    inmate_id            BIGINT NOT NULL REFERENCES inmates(id),
    visitor_name         VARCHAR(255) NOT NULL,
    visitor_phone        VARCHAR(255),
    visitor_id_number    VARCHAR(255),
    relationship_to_inmate VARCHAR(255),
    visit_date           DATE NOT NULL,
    visit_time           TIME,
    purpose              VARCHAR(255) DEFAULT 'FAMILY',
    duration_minutes     INTEGER DEFAULT 60,
    status               VARCHAR(255) DEFAULT 'PENDING',
    officer_notes        VARCHAR(500)
);

-- SEED DATA ---------------------------------------------------------------
INSERT INTO cells(cell_number, block, capacity, cell_type, status) VALUES
('A-101','Block A - Maximum Security',2,'SHARED','OCCUPIED'),
('A-102','Block A - Maximum Security',2,'SHARED','OCCUPIED'),
('B-201','Block B - Medium Security',4,'SHARED','AVAILABLE'),
('C-301','Block C - Minimum Security',6,'SHARED','OCCUPIED'),
('D-401','Block D - Isolation',1,'ISOLATION','AVAILABLE'),
('B-202','Block B - Medium Security',1,'SINGLE','AVAILABLE')
ON CONFLICT DO NOTHING;

INSERT INTO roles(name, description, permission_level) VALUES
('WARDEN','Prison Warden — highest authority',5),
('GUARD','Security guard — patrols and controls inmates',3),
('NURSE','Medical staff — provides healthcare',3),
('ADMINISTRATOR','Handles records and administration',4),
('COUNSELOR','Rehabilitation counselor',2)
ON CONFLICT DO NOTHING;

INSERT INTO locations(street_address, city, province_name, province_code, postal_code) VALUES
('45 Mthembu Street','Soweto','Gauteng','GP','1804'),
('12 Berea Road','Durban','KwaZulu-Natal','KZN','4001'),
('88 Commissioner Street','Johannesburg','Gauteng','GP','2001'),
('22 Voortrekker Road','Cape Town','Western Cape','WC','8001'),
('7 Church Street','Pretoria','Gauteng','GP','0002')
ON CONFLICT DO NOTHING;

INSERT INTO inmates(full_name, inmate_number, crime, sentence_years,
                    admission_date, release_date, status, risk_level, gender,
                    date_of_birth, cell_id, location_id)
VALUES
('Thabo Nkosi','PMS-2024-001','Armed Robbery',12,'2022-03-15','2034-03-15','ACTIVE','HIGH','MALE','1990-07-20',1,1),
('Sipho Dlamini','PMS-2024-002','Drug Trafficking',8,'2023-01-10','2031-01-10','ACTIVE','MEDIUM','MALE','1988-04-05',1,2),
('Nomsa Khumalo','PMS-2024-003','Fraud and Corruption',5,'2023-06-22','2028-06-22','ACTIVE','LOW','FEMALE','1985-11-30',4,3),
('Pieter van der Merwe','PMS-2024-004','Murder',25,'2019-09-03','2044-09-03','ACTIVE','MAXIMUM','MALE','1975-02-14',2,4),
('Ayanda Cele','PMS-2024-005','Assault GBH',3,'2024-01-05','2027-01-05','ACTIVE','MEDIUM','MALE','1999-08-12',4,5)
ON CONFLICT DO NOTHING;
