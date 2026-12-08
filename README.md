# Health: hospital management system

A desktop application for a hospital network. Patients, doctors and administrators each have their own account; patients book appointments with doctors, and administrators share documents with staff. It is written in Java following the MVC pattern and stores its data in MySQL through JDBC.

This was a team project for my Object-Oriented Programming course at Universidad Nacional de Colombia. **I built the backend**: the MySQL schema, the data access layer with the full CRUD, and the controllers that connect it to the interface. The Swing interface is a basic prototype; the interesting part of this repository is the layer behind it.

## What it does

- Register and log in as a patient, doctor or administrator. Each role is stored in its own table that extends a shared `Usuario` table.
- Book, look up, reschedule and cancel medical appointments.
- Update or delete a user profile.
- Let administrators upload, replace and delete a shared PDF that other roles can download.

## Architecture

```text
src/
├── model/
│   ├── entidades/     # Usuario, Paciente, Medico, Admin, CitaMedica
│   └── BaseDatos/     # JDBC data access: ConexionBD, UsuarioDB, CitaMedicaBD
├── controller/        # AuthController, UsuarioController, CitaController, ArchivoController
└── GIU/               # Swing forms: login and one menu per role
```

The views never talk to the database. A form calls a controller, the controller validates the request and calls the data access class, and the data access class runs the SQL with `PreparedStatement`.

| Class | Responsibility |
|---|---|
| `UsuarioDB` | Create, find, update and delete users; check credentials; insert into the right role table |
| `CitaMedicaBD` | Create, find, reschedule and delete appointments |
| `AuthController` | Login and registration |
| `CitaController` | Appointment rules for patients |
| `ArchivoController` | Role-checked upload, download and deletion of the shared file |

## Tech

Java, JDBC, MySQL 8 and Swing (IntelliJ GUI Designer). The UML class diagram is in `Diagramas UML/`.

## Run it locally

1. Create the database with `Bases De Datos Prueba/Base Datos Hospital.sql`.
2. Add [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) to the project's libraries.
3. Set the connection through environment variables:

   ```bash
   DB_URL=jdbc:mysql://localhost:3306/health
   DB_USER=root
   DB_PASSWORD=your_password
   ```

4. Run `GIU.LoginGUI` from IntelliJ IDEA.

## What I would improve next

- Hash passwords instead of storing them as plain text.
- Move to a build tool (Maven or Gradle) so dependencies install automatically.
- Add unit tests for the controllers.
