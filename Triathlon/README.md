# Triathlon Competition Management System - Week 4 updates

### 1. Model (triathlon.model)
Contains the domain classes which define the entities of the system, supporting serialization and standardized ID management.
* **Entity**: The generic base class for all entities, providing `getId` and `setId` methods.
* **Referee**: Manages referee data for authentication (firstName, lastName, username, password).
* **Participant**: Represents the competitors enrolled in the triathlon.
* **Race**: Defines the specific challenges/trials within the competition.
* **Result**: Links participants with races and stores the points obtained.

---

### 2. Repository (triathlon.repository)
Contains the design and implementation for data storage and retrieval using **JDBC** and **SQLite**.
* **Repository**: Generic interface defining standard CRUD operations.
* **Specific Interfaces**: `IParticipantRepository`, `IRefereeRepository`, `IRaceRepository`, `IResultRepository` extending the generic interface.
* **Database Implementations (NEW)**:
    * `ParticipantDbRepository`: Handles CRUD for participants in the DB.
    * `RefereeDbRepository`: Manages referee data and login validation.
    * `RaceDbRepository`: Manages the competition trials.
    * `ResultDbRepository`: Handles complex queries for scores and race results.
* **DbUtils**: A utility class that manages database connections using a Singleton-like pattern and `Properties` configuration.

---

### 3. Infrastructure & Logging
Focuses on application monitoring and configuration.
* **Log4j2**: Integrated logging framework used to track application flow via `TRACE` and `INFO` levels for all database operations.
* **Database Configuration**: Managed through `db.properties` to ensure the application is portable and easy to configure.
* **Main Class**: A central testing point implemented to demonstrate the full flow: loading properties, initializing all DB repositories, and verifying CRUD/Login functionality.

