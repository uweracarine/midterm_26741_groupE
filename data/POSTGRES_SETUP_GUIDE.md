# 🐘 PostgreSQL Database Setup Guide

## Prerequisites
1. **Install PostgreSQL** (version 12 or higher)
2. **Install pgAdmin** (recommended GUI tool)
3. **Java 17+** installed
4. **Maven** installed

## Step-by-Step Setup

### 1. Install PostgreSQL
Download from: https://www.postgresql.org/download/

During installation:
- Set password: `postgres` (or your preferred password)
- Port: `5432` (default)
- Locale: Your preferred locale

### 2. Create Database
Open pgAdmin or PostgreSQL command line:

```sql
-- Create the database
CREATE DATABASE prison_management_db;

-- Connect to the database
\c prison_management_db;

-- Create a dedicated user (optional but recommended)
CREATE USER prison_user WITH PASSWORD 'secure_password';
GRANT ALL PRIVILEGES ON DATABASE prison_management_db TO prison_user;
```

### 3. Execute Schema and Data Scripts
Run the scripts in this order:

1. **Schema Creation** (`postgres_schema.sql`)
   ```bash
   psql -U postgres -d prison_management_db -f postgres_schema.sql
   ```

2. **Data Population** (`postgres_data.sql`)
   ```bash
   psql -U postgres -d prison_management_db -f postgres_data.sql
   ```

### 4. Configure Your Application
Update your `application.properties`:

```properties
# Replace the H2 configuration with:
spring.datasource.url=jdbc:postgresql://localhost:5432/prison_management_db
spring.datasource.username=postgres
spring.datasource.password=your_actual_password
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

### 5. Run Your Application
```bash
cd c:\xampp\htdocs\WEB_TECH_MIDTERM_EXAM\PRISON_MANAGEMENT_SYSTEM
.\mvnw.cmd spring-boot:run
```

## Verification Queries

After setup, run these queries to verify everything is working:

```sql
-- Check all table counts
SELECT 
    'Provinces' as entity, COUNT(*) as count FROM provinces
UNION ALL
SELECT 'Districts', COUNT(*) FROM districts
UNION ALL
SELECT 'Sectors', COUNT(*) FROM sectors
UNION ALL
SELECT 'Administrative Cells', COUNT(*) FROM administrative_cells
UNION ALL
SELECT 'Villages', COUNT(*) FROM villages;

-- View complete administrative hierarchy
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

-- Check prison data
SELECT 
    'Inmates' as entity, COUNT(*) as count FROM inmates WHERE status = 'ACTIVE'
UNION ALL
SELECT 'Staff', COUNT(*) FROM staff WHERE status = 'ACTIVE'
UNION ALL
SELECT 'Prison Cells', COUNT(*) FROM cells;
```

## Connection Details

- **Database Name**: `prison_management_db`
- **Host**: `localhost`
- **Port**: `5432`
- **Username**: `postgres` (or your created user)
- **Password**: Your PostgreSQL password

## Troubleshooting

### Common Issues:

1. **Connection refused**: 
   - Ensure PostgreSQL service is running
   - Check if port 5432 is not blocked

2. **Authentication failed**:
   - Verify username/password
   - Check pg_hba.conf file permissions

3. **Schema validation errors**:
   - Ensure you ran schema script before data script
   - Check for any syntax errors in the scripts

## Postman Testing Endpoints

Once your application is running, test these endpoints:

- **GET** `/api/inmates` - Get all inmates
- **GET** `/api/inmates/search/province/Kigali City` - Search by province
- **GET** `/api/staff` - Get all staff
- **POST** `/api/inmates` - Create new inmate
- **GET** `/api/reports/statistics` - Get prison statistics

The database is now ready with the complete Rwanda administrative structure!