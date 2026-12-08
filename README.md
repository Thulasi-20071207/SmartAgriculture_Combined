# Smart Agriculture - Combined Project

This project combines the original `SmartAgricultureSystem` Java packages with the
Spring Boot + ESP32 serial dashboard project.

## Main structure

- `src/main/java/com/smartagriculture/` - Spring Boot app, REST API, dashboard controller and ESP32 serial reader
- `src/main/java/dao/`, `database/`, `model/`, `service/`, `sensor/`, `server/`, `alerts/`, `datastructures/`, `client/` - original Java backend modules
- `src/main/resources/templates/dashboard.html` - live dashboard
- `legacy-demo-sources/` - original standalone test/demo Java files, kept separate from the application build

## Requirements

- JDK 17 or later
- Maven 3.8+
- MySQL (only needed for DAO/database operations)
- ESP32 connected by USB (only needed for live serial sensor readings)

## Configure

Set the environment variables from `.env.example` in your operating system.
Do not commit real database passwords to GitHub.

On Windows PowerShell, for the current terminal session:

```powershell
$env:SMART_AGRI_DB_URL="jdbc:mysql://localhost:3306/SmartAgricultureDB"
$env:SMART_AGRI_DB_USER="root"
$env:SMART_AGRI_DB_PASSWORD="your_mysql_password"
$env:SMART_AGRI_SERIAL_PORT="COM3"
```

Change `COM3` to the actual ESP32 port shown in Device Manager.
Close Arduino Serial Monitor before starting the application because the serial port
usually cannot be opened by two programs at the same time.

## Run

From the folder containing `pom.xml`:

```bash
mvn spring-boot:run
```

Open:

- Dashboard: http://localhost:8080/dashboard
- Latest sensor API: http://localhost:8080/api/sensors/latest

## Important integration notes

- The Spring Boot Java files have been moved from the incorrect `src/main/resources/java`
  location into Maven's standard `src/main/java` source folder.
- The original Java package names have been preserved to reduce changes to existing code.
- The old hard-coded database password was removed. Set `SMART_AGRI_DB_PASSWORD`.
- Serial port is configurable using `SMART_AGRI_SERIAL_PORT`.
- The existing DAO classes expect the original MySQL database and table names. This ZIP
  does not include a verified database schema or migration script, so create/use the
  matching database tables before testing database operations.
- The original demo/test classes are preserved in `legacy-demo-sources`; they are not
  automatically run by Maven.
- This is a structural integration. Hardware, database connectivity and full runtime
  behavior still need to be tested on the user's computer.
  ## Live Dashboard
  [Open Smart Irrigation Dashboard](https://smartagriculture-combined.onrender.com/dashboard)
