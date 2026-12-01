# Classroom Attendance System

Classroom Attendance System is a JavaFX desktop application for recording and
monitoring attendance in lessons. The system is intended for students,
teachers and administrators in an educational organisation. Students can log
in, mark their attendance and review their attendance history and percentage.
Teachers can manage courses and lessons, view student attendance and edit
attendance records. Administrators can manage the system's user data.

The main objective is to replace manual attendance handling with a shared,
structured system. This reduces recording errors, makes attendance information
available to the appropriate users and gives teachers a more efficient way to
manage lessons.

## Setup and execution

### Prerequisites

Install the following before running the project locally:

1. JDK 21 and Maven 3.9 or newer
2. Git
3. Access to the MariaDB instance, including the required Metropolia VPN
   connection, when using the shared database
4. JavaFX desktop support supplied by the Maven dependencies

### Clone and configure

```bash
git clone https://github.com/Andrei1033/-Ohjelmistotuotantoprojekti-1-TX00EY27-3012.git
cd -Ohjelmistotuotantoprojekti-1-TX00EY27-3012/Classroom_Attendance_System
```

Review `src/main/resources/database.properties` and configure the database URL,
username and password for the environment. Do not publish real credentials.
The SQL schema and sample data can be loaded into a suitable MariaDB database
using [`Classroom_Attendance_System_2.sql`](Documents/SQLKaaviot/Classroom_Attendance_System_2.sql)
from the repository root.

### Build and test

```bash
mvn clean test
mvn clean package
```

The package command produces
`target/Classroom_Attendance_System.jar`, an executable fat JAR containing the
application dependencies.

### Run locally

From the `Classroom_Attendance_System` directory:

```bash
mvn javafx:run
```

Alternatively, run the packaged application:

```bash
java -jar target/Classroom_Attendance_System.jar
```

The application opens a JavaFX login window. A working database connection is
required for login and database-backed operations.

## Localization

The application currently supports five languages:

| Language | Locale resource |
| --- | --- |
| Finnish | `fi-FI` |
| English | `en-EN` |
| Russian | `ru-RU` |
| Japanese | `ja-JP` |
| Arabic | `ar-AR` |

Language selection is available in the login window and in the navigation
sidebar of the teacher and administrator views. Select a language from the
language dropdown before logging in, or change it while using a supported
role-specific view. The selected language is applied immediately to the
current view. Arabic also changes the user interface layout to
right-to-left (RTL), including the administrator's add and edit user
dialogs.

To run a localized version:

1. Start the application with `mvn javafx:run` or with the packaged JAR as
   described above.
2. Select the required language from the dropdown in the login window.
3. Log in to open the localized student, teacher or administrator view.

Localization is implemented with Java `ResourceBundle` property files. The
translation resources are stored in
`Classroom_Attendance_System/src/main/resources/`:

- `MessagesBundle_fi_FI.properties`
- `MessagesBundle_en_EN.properties`
- `MessagesBundle_ru_RU.properties`
- `MessagesBundle_ja_JP.properties`
- `MessagesBundle_ar_AR.properties`

The shared localization service is
`src/main/java/com/example/app/Localisation/i18n.java`. It defines the
supported languages, loads the matching resource bundle and provides
translated strings to the JavaFX views. `FontSupport.java` selects
script-compatible fonts and enables RTL layout for Arabic. When adding or
changing UI text, add the same translation key to every
`MessagesBundle_*.properties` file and use `i18n.t("key")` in the view.

### Localization resources and responsibilities

- **Translators:** Finnish, English, Russian, Japanese and Arabic language
  reviewers maintain the corresponding message-bundle values and verify
  wording in the running application.
- **Localization tools:** Java `ResourceBundle`, UTF-8 `.properties` files,
  the shared `i18n` service and `FontSupport` are the localization tools used
  by the project. No external translation platform is required.
- **CMS:** No CMS is applicable. This is a desktop application, so
  translations are version-controlled with the source code rather than
  managed through a web content management system.

Keep message keys consistent across all bundles. Test language changes with
`mvn clean test`, and manually check Arabic screens and dialogs for RTL
alignment after changing layout or translated text.

### Database Localization Strategy

The application supports multiple languages, including English, Finnish, Russian, Arabic and Japanese.

The database already supports UTF-8 (utf8mb4) encoding, allowing it to store and retrieve characters from all supported languages correctly.

As an additional localization improvement, we introduced a `preferred_language` column in the `users` table.

This allows the application to:

- Store each user's preferred interface language.
- Provide statistics showing the distribution of language preferences among users.

Language preferences are stored using standard language codes (e.g. `en`, `fi`, `ru`, `ar`, `ja`).

Existing user information and application data are preserved during the database schema update.

### Run with Docker

The included multi-stage [`Dockerfile`](Classroom_Attendance_System/Dockerfile)
builds the application with Java 21, installs the libraries required by
JavaFX and starts it with Xvfb. From `Classroom_Attendance_System`:

```bash
docker build -t classroom-attendance-system .
docker run --rm --mount type=bind,source="${PWD}/src/main/resources/database.properties",target=/config/database.properties,readonly -e DATABASE_CONFIG_FILE=/config/database.properties classroom-attendance-system
```

For the published image:

```bash
docker pull andrei1033/classroom_attendance_system:latest
docker run --rm andrei1033/classroom_attendance_system:latest
```

Published images may predate the fixes here; build locally for the Kubernetes
workflow below. The local image excludes database credentials, so supply the
configuration mount shown above. Docker runs the window on an invisible display.

### Run with Kubernetes (local Minikube)

Install Docker Desktop, Minikube and kubectl, and start Docker Desktop with
Linux containers. Run these commands from `Classroom_Attendance_System`.
The dedicated `classroom-local` cluster keeps this deployment separate from
other Kubernetes environments.

```bash
minikube start -p classroom-local --driver=docker
docker build -t classroom-attendance-system:k8s-v1 .
minikube -p classroom-local image load classroom-attendance-system:k8s-v1
kubectl --context=classroom-local apply -f k8s/namespace.yaml
```

Copy `k8s/database.properties.example` to `k8s/database.properties.local`
and enter the MariaDB URL, username and password. This local file is ignored
by Git. The database must be reachable from inside the cluster (including
VPN routing if needed); `localhost` refers to the pod, not your computer.
Initialize the database with the SQL schema linked above if necessary.

```bash
kubectl --context=classroom-local -n classroom create secret generic classroom-db --from-file=database.properties=k8s/database.properties.local
kubectl kustomize k8s
kubectl --context=classroom-local apply -k k8s
kubectl --context=classroom-local -n classroom set image deployment/classroom-attendance classroom-attendance=classroom-attendance-system:k8s-v1
kubectl --context=classroom-local -n classroom rollout status deployment/classroom-attendance --timeout=180s
kubectl --context=classroom-local -n classroom get pods
kubectl --context=classroom-local -n classroom logs deployment/classroom-attendance
```

The manifest retains the published `khaledmarai/classroom_system:latest`
image; the `set image` command selects the freshly built local version with
the container and external configuration fixes. Reapply that command after
`apply -k`. For a shared cluster, publish the corrected image with a versioned
tag and update the deployment's image before applying it. For subsequent local
builds, use a new tag (for example `k8s-v2`) in the build, image-load and set-image
commands to avoid reusing a cached image.

The Secret is mounted at `/config/database.properties`, and
`DATABASE_CONFIG_FILE` tells the application to read it instead of the bundled
configuration. Never commit credentials. After changing the Secret, restart
the application:

```bash
kubectl --context=classroom-local -n classroom rollout restart deployment/classroom-attendance
kubectl --context=classroom-local -n classroom rollout status deployment/classroom-attendance --timeout=180s
```

This is a **JavaFX desktop application**. Xvfb provides an invisible display
inside the container; Kubernetes does not expose an interactive window or web
page. There is no HTTP server, so no Service or Ingress is needed. Use the local
desktop launch instructions for interactive use. Startup and readiness probes
check that the Java process exists; they do not verify database connectivity or
successful login. Tini starts the virtual-display launcher as a child process so
Xvfb can signal that its display is ready.

For startup errors, use `kubectl --context=classroom-local -n classroom describe
pods` and the logs command above. To remove the application, run
`kubectl --context=classroom-local delete namespace classroom` (this also deletes
its Secret). To remove the entire dedicated local cluster, run
`minikube delete -p classroom-local`.

## Features

- Role-based login for students, teachers and administrators
- Student attendance marking and attendance history
- Attendance percentage calculation
- Teacher course and lesson management
- Teacher attendance review and editing
- User profile management
- Persistent storage of users, courses, lessons and attendance records

## Technology stack and dependencies

| Area | Technology |
| --- | --- |
| Language and runtime | Java 21 |
| Build tool | Apache Maven; the CI/Docker build uses Maven 3.9.6 |
| User interface | JavaFX 21.0.4 (`javafx-controls`) |
| Production database | MariaDB, accessed through MariaDB Java Client 3.5.6 |
| Additional JDBC driver | MySQL Connector/J 8.4.0 |
| Test database | H2 2.2.224 in MySQL compatibility mode |
| Unit and integration testing | JUnit Jupiter 5.11.4, Mockito 5.23.0 |
| JavaFX UI testing | TestFX 4.0.18 |
| Coverage | JaCoCo 0.8.12 |
| Configuration and localization | Java properties files, Java `ResourceBundle` and dotenv-java 3.0.0 |
| Packaging | Maven Shade Plugin 3.5.1 creates an executable fat JAR |
| Containerisation | Docker with Eclipse Temurin 21 JRE and Xvfb |
| Continuous integration | Jenkins (`Jenkinsfile`) |
| Collaboration and design | GitHub, Trello and Figma |

The application source is in
[`Classroom_Attendance_System`](Classroom_Attendance_System). Runtime database
configuration is read from
`Classroom_Attendance_System/src/main/resources/database.properties`. The
test configuration in `src/test/resources/database.properties` points to an
in-memory H2 database, so the automated tests do not require the shared
MariaDB server. Database credentials must be supplied through the local
configuration and must not be committed to the repository.

Localized UI text is stored in the `MessagesBundle_*.properties` files in
`Classroom_Attendance_System/src/main/resources`. The JavaFX views retrieve
translations through `Localisation.i18n`, while shared styling is defined in
[`style.css`](Classroom_Attendance_System/src/main/resources/style.css).

## Design and development methodology

### Architecture

The application uses a layered architecture with MVC responsibilities:

- **View:** JavaFX screens in `src/main/java/com/example/app/View` render the
  login, student, teacher and administrator interfaces.
- **Controller:** Classes in `.../Controller` handle user actions, validate
  input and coordinate views and data access.
- **Model:** Classes in `.../Model` represent users, roles, courses, lessons
  and attendance records.
- **DAO/data-access layer:** Classes in `.../DaoElements` contain SQL
  operations for users, courses, lessons, teachers and attendance.
- **Database layer:** `DatabaseConnection` centralises JDBC connection
  creation from `database.properties`.

The application starts in `Main`, which launches the JavaFX `App`. After a
successful login, `LoginController` selects the start page according to the
user's role. DAOs use prepared statements and try-with-resources for database
operations. This separation keeps UI code independent from SQL and makes
controllers and models testable with stubs, H2 and Mockito.

Core functionality was implemented incrementally. The login flow validates
input, loads a user through `UserDao` and routes the user to the correct
role-specific view. Controllers pass user actions to DAOs, which execute
prepared SQL statements and map result sets to model objects. JavaFX views
provide the screens and controls for each role, while CSS provides shared
visual styling. The database design uses foreign keys and constraints so that
attendance cannot reference a non-existent student or lesson and duplicate
student/lesson records are prevented.

### Data model

The MariaDB schema is defined in
[`Classroom_Attendance_System_2.sql`](Documents/SQLKaaviot/Classroom_Attendance_System_2.sql).
Its central entities are:

- `users`, with a unique email and a `student`, `teacher` or `admin` role
- `courses`, owned by a teacher
- `course_students`, the many-to-many relationship between courses and students
- `lessons`, belonging to a course and constrained to a valid time interval
- `attendance`, linking a student to a lesson with `present`, `absent`, `late`
  or `excused` status

Foreign keys, unique constraints and check constraints protect the data model.
The ER and relational database designs are available in
[`ER_Kaavio.png`](Documents/Kaaviot/ER_Kaavio.png) and
[`Relaatiotietokantakaavio.png`](Documents/SQLKaaviot/Relaatiotietokantakaavio.png).
The use-case design is available in
[`Käyttötapauskaavio.pdf`](Documents/Kaaviot/Käyttötapauskaavio.pdf).
The project's UML/class and other visual design material is collected in
[`Visio.pdf`](Documents/Visio.pdf) and the data-modelling document
[`Classroom Attendance System Datamallinnus (1).pdf`](Documents/Kaaviot/Classroom%20Attendance%20System%20Datamallinnus%20(1).pdf).

### Development process

Development followed an Agile/Scrum-inspired process. Work was organised in
user stories in a Trello Product Backlog and delivered in sprints. The team
used sprint planning, implementation, review and testing activities to
incrementally develop the UI, database operations and role-specific
functionality. Figma was used for UI planning and the project documentation
and design artefacts are stored in the `Documents` directory.

## Functional testing

Verification combines automated Java tests, database CRUD verification and
CI automation.
Jenkins automates the build and test process, while JaCoCo generates test coverage 
reports to help evaluate the extent of the automated tests.

### Automated tests

The test source tree contains tests for:

- controllers and role-based navigation
- DAOs and database connection behaviour
- model classes and validation
- JavaFX views using TestFX
- mocked collaborators using Mockito

Run the complete automated suite with:

```bash
cd Classroom_Attendance_System
mvn clean test
```

The Maven build creates Surefire reports under `target/surefire-reports` and a
JaCoCo HTML report under `target/site/jacoco`. The Jenkins pipeline also runs
the tests and publishes JaCoCo coverage after the build. The generated report
is available at `target/site/jacoco`, and the execution data is stored in
`target/jacoco.exec`.

### Database verification

The SQL test results in
[`crud db test result.txt`](Documents/SQLKaaviot/crud%20db%20test%20result.txt)
document successful checks for:

- Create, read, update and delete operations
- Foreign-key relationships
- Unique email and student/lesson constraints
- Attendance-status and lesson-time check constraints

The SQL script includes representative sample data for users, courses,
lessons and attendance records. When testing against MariaDB, use a test
database or a disposable dataset rather than modifying shared production
data.

## Continuous integration

`Jenkinsfile` defines the following pipeline:

1. Check out the `main` branch.
2. Build and install with Maven.
3. Run the test suite.
4. Generate and publish JaCoCo coverage.
5. Build the Docker image.
6. Push the image to Docker Hub.

The Jenkins agent therefore verifies compilation, tests and packaging before
publishing a new container image.

## Project documentation

Additional project material is available in [`Documents`](Documents),
including the project plan, UI and data-model designs, use-case diagram and
SQL verification results.

## Fixing and reporting Sonarqube founded issues

- Hard-coded default password hash removed. Value is now injected via DEFAULT_PASSWORD_HASH environment variable. SonarQube issue S2068 resolved.

- Issue: SonarQube flagged `e.printStackTrace()` and `System.err.println(...)` in the DAO layer (rule S4507). These write raw exception details to the console, may leak internal information in production, and cannot be centrally controlled.

- Fix Applied: Replaced all `printStackTrace()` and `System.err.println(...)` calls with `java.util.logging.Logger` in `LessonDao`, `AttendanceDao`, and `CourseDao`. Each class now has a `private static final Logger` field, and exceptions are logged at `Level.SEVERE` with the full exception object.

- SonarQube detected a potentially unsafe regular expression in EMAIL_PATTERN that could cause excessive backtracking and potentially lead to a stack overflow with large or malicious inputs. To resolve this issue, possessive quantifiers (++) were introduced to prevent unnecessary backtracking during email validation. This improves the regex performance and protects against potential Regular Expression Denial of Service (ReDoS) attacks. The existing email validation functionality remains unchanged.

- Code duplication was reduced from 8.8% to 2.4% (below the 3.0% quality gate)

# Sprint 7 – Testing and Documentation

## 1. Testing Results and Identified Issues

During Sprint 7, all team members conducted usability evaluations and functional testing of the Classroom Attendance System. Several usability and functional issues were identified across the login, administrator and teacher interfaces.

The following table summarizes all issues identified during testing, including improvements implemented by team members and issues selected for further correction.


| No. | Page / Component | Issue Identified | Improvement / Proposed Fix | Status |
|---|---|---|---|---|
| 1 | Login Page (H1-5, H1-8) | No error message is displayed when incorrect email or password is entered. | Implement clear error messages to inform users when login credentials are incorrect. | Identified – Fix pending |
| 2 | Admin Page – Add New User (H1-3) | The form clears all previously entered information when an already registered email address is submitted. | Preserve entered information and highlight the email field when a duplicate email is detected. | Identified – Fix pending |
| 3 | Admin Page – Add New User | The user creation form does not contain a Last Name field. | Investigate the project requirements and add a Last Name field if required. | Identified – Requirements to be checked |
| 4 | TeacherCoursePage (H1-9) | Students who are already enrolled in a course are still displayed when the teacher adds students. | Filter out already enrolled students and prevent duplicate course enrollment. | Identified – Fix pending |
| 5 | Logout Button (H1-4) | The Logout button has a smaller font size compared to other buttons. | Increase the font size to improve readability and maintain visual consistency. | Identified – Fix pending |
| 6 | Language Selection | Language options were not fully visible when the application was displayed in fullscreen mode. | Improved the language selection menu to support scrolling, allowing users to access all available language options. | Fixed |
| 7 | Admin Page – User List | Newly created users appeared in an incorrect position in the user list. | Corrected the user list ordering so newly created users appear in the intended position. | Fixed |
| 8 | Teacher Page | Some parts of the teacher interface had inconsistent or insufficient styling. | Improved the styling of relevant teacher interface components to provide a more consistent appearance. | Fixed |
| No. | Page / Component | Issue Identified | Improvement / Proposed Fix | Status |

## Summary of all fixes and improvements

The Sprint 7 evaluation resulted in five usability and functional findings from the individual evaluation and three additional improvements implemented by team members.

The completed improvements addressed language selection, administrator user list ordering and teacher interface styling.

The remaining identified issues were documented for further correction and verification. Their status will be updated after implementation and retesting.

## 3. Specification and Architecture Changes

The improvements implemented during this sprint mainly concerned user interface behaviour, usability and existing application functionality.

# Team

**SEP1 Team 3**

- Khaled Marai
- Aaro Haavisto
- Andrei Tsizikov
- Sidiiq Mohamed
