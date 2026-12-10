# Classroom Attendance System

## 1. Project Overview

Classroom Attendance System is a JavaFX desktop application for recording and monitoring attendance in lessons. It is designed for students, teachers and administrators in an educational organisation.

Students can sign in, view their courses, mark attendance where the application permits it, and review their attendance history and attendance percentage. Teachers can manage courses and lessons, enrol students, view attendance and edit attendance records. Administrators can manage user accounts and roles.

The project uses Java 21, JavaFX, Maven and MariaDB. It also includes automated tests, Jenkins-based continuous integration, Docker packaging and Kubernetes deployment manifests.

The project is organised into eight sprints, each lasting two weeks, for a total planned duration of 16 weeks.

## 2. Product Vision

### Vision statement

The goal of Classroom Attendance System is to provide a user-friendly and efficient attendance-management application that reduces the manual work involved in recording attendance and makes attendance information easier for students and teachers to access.

### Problem being addressed

Recording and tracking attendance manually can be time-consuming and may lead to errors, especially when there are many students and lessons. The application stores attendance information in a database so that it can be reviewed and managed later.

### Target users

- **Students:** view their own courses and attendance information.
- **Teachers:** create and manage courses and lessons, enrol students, record and review attendance, and edit attendance records.
- **Administrators:** create, edit and manage user accounts and roles.

### Main goals and features

- Role-based login for students, teachers and administrators.
- Course and lesson management.
- Student enrolment in courses.
- Attendance statuses: present, absent, late and excused.
- Student attendance history and attendance percentage.
- Teacher attendance review and editing.
- User account management.
- A multilingual JavaFX user interface, including right-to-left layout support for Arabic.
- Persistent storage in MariaDB.

### Definition of success

The project is considered successful when the main role-specific workflows work, attendance information is stored and retrieved correctly, users can access the functions permitted for their roles, and the application can be built, tested and run using the documented instructions.

### Project scope

The original project plan includes attendance recording, course and lesson management, attendance history and reporting, a JavaFX user interface and MariaDB persistence.

The original plan lists the following items as outside the project scope:

- A mobile application.
- Automatic identification, for example facial recognition.
- Email or SMS notifications.
- Integration with existing school systems.
- Automatic attendance recording without student input.
- Advanced analytics and prediction.
- Publishing the system as a commercial service.

## 3. Project Plan and Sprint Structure

### Development methodology

The project followed an Agile/Scrum-inspired approach. Work was organised into user stories and tasks in Trello, divided into sprints, and tracked through planning, implementation, testing and review activities. GitHub was used for source control and project documentation. Figma was used for interface planning.

The course README instructions specify eight sprints, each two weeks long. The project plan PDF contains an earlier eight-week MVP schedule and a four-sprint outline. The sprint documentation available in this repository covers Sprints 5–8. The summaries below distinguish documented work from early project-plan information.

| Sprint | Main focus | Planning | Review                                                                  |
|---|---|---|-------------------------------------------------------------------------|
| Sprint 1 | Project planning, product vision, scope, risks and backlog | [Sprint 1 plan](Documents/Sprint_1/Sprintti1_suunnitelma.md) | [Sprint 1 review](Documents/Sprint_1/Sprintti1_katselmointiraportti.md) |
| Sprint 2 | Requirements, use cases, database design and testing strategy | [Sprint 2 plan](Documents/Sprint_2/Sprintti2_suunnitelma.md) | [Sprint 2 review](Documents/Sprint_2/Sprintti2_katselmointiraportti.md) |
| Sprint 3 | JavaFX UI implementation, automated testing, code coverage and Jenkins CI | [Sprint 3 plan](Documents/Sprint_3/Sprintti3_suunnitelma.md) | [Sprint 3 review](Documents/Sprint_3/Sprintti3_katselmointiraportti.md) |
| Sprint 4 | Docker containerisation and container-based development/testing | [Sprint 4 plan](Documents/Sprint_4/Sprintti4_suunnitelma.md) | [Sprint 4 review](Documents/Sprint_4/Sprintti4_katselmointiraportti.md) |
| Sprint 5 | UI localisation, language selection and Arabic right-to-left support. Database-localisation work was planned during this sprint, with implementation treated as Sprint 6 work. | [Sprint 5 plan](Documents/Sprint_5/Sprintti5_suunnitelma.md) | [Sprint 5 review](Documents/Sprint_5/Sprintti5_katselmointiraportti.md) |
| Sprint 6 | Database localisation, translation data, statistics, architecture documentation, SonarScanner analysis and code refactoring | [Sprint 6 plan](Documents/Sprint_6/Sprintti6_suunnitelma.md) | [Sprint 6 review](Documents/Sprint_6/Sprintti6_katselmointiraportti.md) |
| Sprint 7 | Functional and non-functional testing, UAT, heuristic evaluation, static analysis and bug fixing | [Sprint 7 plan](Documents/Sprint_7/Sprintti7_suunnitelma.md) | [Sprint 7 review](Documents/Sprint_7/Sprintti7_katselmointiraportti.md) |
| Sprint 8 | Documentation, final verification and project finalisation (current sprint) | [Sprint 8 plan](Documents/Sprint_8/Sprintti8_suunnitelma.md) | [Sprint 8 review](Documents/Sprint_8/Sprintti8_katselmointiraportti.md) |

The course schedule is eight sprints × two weeks = **16 weeks**. Separate Sprint 1–4 planning and review reports have not yet been prepared and must be added to the `Documents` folder when completed.

**Sprint 5/Sprint 6 documentation note:** The Sprint 5 plan describes database localisation, while its review describes UI localisation. The Sprint 6 plan and review also describe database localisation. The sprint reports should be checked and their scope descriptions aligned with the work actually completed.
## 4. Sprint 1 – Project Planning and Vision

The initial project planning material defines the problem, target users, goals, scope, deliverables, risks, tools and development approach.

The project plan identifies the following planning activities:

- Define the project vision and objectives.
- Identify students, teachers and administrators as target users.
- Define user stories and requirements.
- Establish the project scope and expected deliverables.
- Plan the development timeline and milestones.
- Use Trello to organise tasks and track progress.
- Identify risks such as schedule delays, technical problems, unclear requirements, communication issues and scope growth.

The product vision document describes a local Java/JavaFX prototype for attendance management.

**Available planning material:**
- [Project plan (PDF)](Documents/Projekti%20Suunitelma.pdf)
- [Product vision (PDF)](Documents/Visio.pdf)

**Sprint-specific planning and review reports:** The separate Sprint 1 planning and review reports still need to be created and added under `Documents/Sprint_1/`.

## 5. Sprint 2 – Requirements and Database

The project requirements describe role-specific attendance workflows and persistent storage.

### Functional requirements summary

- Students can log in, view their courses and review their own attendance records and attendance percentage.
- Teachers can create courses and lessons, enrol students, record attendance, view attendance information and edit attendance records.
- Administrators can create and manage users and assign user roles.
- The system stores users, courses, lessons, enrolments and attendance records in MariaDB.

### Use-case and data-model documentation

- [Use-case diagram (PDF)](Documents/docs/K%23U00e4ytt%23U00f6tapauskaavio.pdf)
- [ER diagram (PNG)](Documents/Kaaviot/ERkaavio.PNG)
- [Relational database diagram (PNG)](Documents/Kaaviot/Reaatiotietokanta.PNG)
- [Data modelling document](Documents/docs/Classroom%20Attendance%20System%20Datamallinnus.pdf)
- [SQL schema and sample data](Documents/docs/Classroom_Attendance_System.sql)

### Database technology and implementation

The application uses MariaDB through JDBC. The SQL schema defines these main entities:

- `users`: user accounts, names, email addresses, password values and roles (`student`, `teacher`, `admin`).
- `courses`: courses and their assigned teacher.
- `course_students`: the many-to-many relationship between courses and students.
- `lessons`: lesson start/end times, topic and associated course.
- `attendance`: attendance status linked to a student and a lesson.

The schema uses primary keys, foreign keys, unique constraints and check constraints. For example, it prevents duplicate attendance records for the same student and lesson and requires a lesson's end time to be later than its start time.

The supplied SQL schema uses MariaDB `utf8mb4` character encoding.

### Unit testing strategy and tools

The project uses JUnit 5 for automated tests, Mockito for mocked dependencies, TestFX for JavaFX UI testing and H2 as an in-memory test database. Maven Surefire runs the test suite. JaCoCo generates code-coverage reports.

**Sprint-specific planning and review reports:** The separate Sprint 2 planning and review reports still need to be created and added under `Documents/Sprint_2/`.

## 6. Sprint 3 – UI Implementation and Continuous Integration

### User interface

The application is a JavaFX desktop application. The source code separates views, controllers, models and database-access classes. The main role-specific interfaces are for students, teachers and administrators.

The project plan and source tree indicate that the interface and core application workflows were implemented incrementally.

### Automated testing and code coverage

The Maven project includes:

- JUnit Jupiter 5.11.4.
- Mockito 5.23.0.
- TestFX 4.0.18.
- JaCoCo 0.8.14.

Run tests from the application directory:

```bash
mvn clean test
```

The JaCoCo HTML report is generated at:

```text
target/site/jacoco/index.html
```

### Jenkins pipeline

The `Classroom_Attendance_System/Jenkinsfile` defines stages for:

1. Checking out the source code.
2. Building and installing the Maven project.
3. Running tests.
4. Generating and publishing JaCoCo coverage.
5. Running SonarQube analysis.
6. Building a Docker image.
7. Pushing the Docker image to Docker Hub.

The pipeline uses Jenkins configuration and credentials for SonarQube and Docker Hub. A successful pipeline run depends on those services and credentials being configured in the Jenkins environment.

**Sprint-specific planning and review reports:** Separate Sprint 3 planning and review files were not present in the supplied repository archive.

**Sprint-specific planning and review reports:** The separate Sprint 3 planning and review reports still need to be created and added under `Documents/Sprint_3/`.

## 7. Sprint 4 – Docker Containerisation

Docker is used to package the Java application and its runtime dependencies into a container image. This helps provide a more consistent build and runtime environment.

### Docker implementation

The project includes a multi-stage `Dockerfile`:

- The build stage uses Maven 3.9.6 with Eclipse Temurin Java 21 to package the application.
- The runtime stage uses Eclipse Temurin Java 21 JRE.
- The runtime image installs Xvfb and supporting Linux libraries required to launch JavaFX in a headless container.
- Tini is used as the container entrypoint helper.
- The application is started from the packaged JAR.

The Docker image is built through the Jenkins pipeline rather than by manually running Docker build commands.

The application is a desktop JavaFX program. Xvfb provides a virtual display inside the container; it does not turn the application into a web application.

### Database connection

The application uses a MariaDB database hosted in the Metropolia environment. Access to the shared database requires a connection to the Metropolia VPN.

The database connection is configured through the application's database properties. The Docker image does not contain database credentials. Database access depends on the appropriate configuration and network connection being available.

### Docker and Jenkins workflow

Jenkins handles the automated build process, including building the application and creating the Docker image. Docker is therefore integrated into the CI/CD pipeline instead of being used as a separate manual deployment procedure.

## 8. Sprint 5 – UI Localisation

The Sprint 5 review records the implementation of UI localisation. The team added language selection, Java `ResourceBundle` resources, Arabic right-to-left (RTL) layout support and font support. The Sprint 5 plan also began planning database localisation, but the team identifies database-localisation implementation as an official Sprint 6 deliverable.

### Supported UI languages

The README and resource files in the application identify five languages:

| Language | Resource file |
|---|---|
| Finnish | `MessagesBundle_fi_FI.properties` |
| English | `MessagesBundle_en_EN.properties` |
| Russian | `MessagesBundle_ru_RU.properties` |
| Japanese | `MessagesBundle_ja_JP.properties` |
| Arabic | `MessagesBundle_ar_AR.properties` |

Language selection is available on the login screen and in the navigation areas of the teacher and administrator views. The selected language is applied to the current view. Arabic requires right-to-left layout handling and script-compatible fonts.

### Localisation implementation

Localisation uses Java `ResourceBundle` and `.properties` files. The shared localisation service is located at:

```text
src/main/java/com/example/app/Localisation/i18n.java
```

`FontSupport.java` provides font and right-to-left support. When adding or changing interface text, the corresponding translation key should be maintained in each language bundle.



### Kubernetes deployment

The repository includes Kubernetes manifests under `Classroom_Attendance_System/k8s/`:

- `namespace.yaml`
- `deployment.yaml`
- `kustomization.yaml`
- `database.properties.example`

The deployment defines one replica and reads database configuration from a Kubernetes Secret mounted at `/config/database.properties`. The `DATABASE_CONFIG_FILE` environment variable points the application to that file.

The manifest includes resource requests and limits, a non-root security context, dropped Linux capabilities and startup/readiness process checks.

Kubernetes is used here to run the desktop application in a container environment. Because the application has no HTTP server and no browser interface, the manifests do not define a web Service or Ingress. A running pod does not provide an interactive desktop window to a remote user.

See the [Kubernetes deployment image](Documents/Kubernestes.png) and the manifests in [`Classroom_Attendance_System/k8s`](Classroom_Attendance_System/k8s/).

### Sprint 5 documents

- [Sprint 5 plan](Documents/Sprint_5/Sprintti5_suunnitelma.md)
- [Sprint 5 review](Documents/Sprint_5/Sprintti5_katselmointiraportti.md)
- [Translation sheet](Documents/classroom_attendance_app_translation_sheet.pdf)

## 9. Sprint 6 – Database Localisation and Architecture Documentation

Sprint 6 focused on extending localisation to the database layer, updating architecture documentation, carrying out static code analysis and refactoring code. The sprint review also states that an acceptance-test plan was prepared; execution of those acceptance tests was not part of the Sprint 6 task.

### Database localisation

The database localisation work supports multilingual data and user language preferences.

The database uses UTF-8 `utf8mb4` character encoding, which supports text in all five application languages: English, Finnish, Russian, Arabic and Japanese.

A `preferred_language` column was introduced in the `users` table. It stores each user's preferred interface language and can also be used to produce statistics about language preferences.

Language preferences use standard short language codes:

- `en` – English
- `fi` – Finnish
- `ru` – Russian
- `ar` – Arabic
- `ja` – Japanese

The Sprint 6 review also records that a translation table was added to support localised database content. Existing user information and application data are intended to be preserved during the database schema update.

The Sprint 6 team-work table additionally records database-localisation work and the addition of statistics rows, alongside SonarScanner work and code refactoring. The exact class referred to in the task note as a “quality class” is not named in the report, so this README does not guess its class name.


### Architecture documentation

The repository contains diagrams and design documents, including:

- [Class diagram](Documents/Kaaviot/LuokkaKaavio.png)
- [Use-case diagram](Documents/Kaaviot/K%C3%A4ytt%C3%B6tapausKaavio.PNG)
- [Sequence diagram](Documents/Kaaviot/Sekvenssikaavio.png)
- [Deployment diagram](Documents/Kaaviot/Sijoittelukaavio.png)
- [Teacher activity diagram](Documents/Kaaviot/OpettajaAktiviteetiKaavio.png)
- [Data modelling document](Documents/docs/Classroom%20Attendance%20System%20Datamallinnus.pdf)
- [Package and interface documentation](Documents/docs/Pakkaukset%20ja%20rajapinnat.pdf)

### Static analysis and refactoring

The project used SonarQube and SonarScanner for static analysis. The Sprint 6 review reports code cleanup and refactoring, including:

- Replacing some terminal output with logging.
- Improving error handling.
- Extracting repeated messages into constants.
- Removing obsolete TODO comments, imports and methods.
- Clarifying names of properties and private instances.

The separate [statistical code-analysis report](Documents/Tilastotietojen%20dokumentaatio.pdf) records an earlier analysis snapshot. Its figures should not be treated as the final/current SonarQube results without a newer report.

### Acceptance-test planning

The repository includes an [acceptance-test plan](Documents/docs/Hyv%C3%A4ksymistestisuunnitelma%20%281%29.pdf). It defines acceptance criteria and test cases for localisation, UTF-8 data handling, date/time and percentage formatting, JavaFX layout, language selection, performance and automated test coverage.

The acceptance-test plan contains an outdated reference to Russian. Russian is not one of the application's supported languages; the correct language is Russian. Update the acceptance-test plan so that it consistently lists Finnish, English, Russian, Japanese and Arabic.

### Sprint 6 documents

- [Sprint 6 plan](Documents/Sprint_6/Sprintti6_suunnitelma.md)
- [Sprint 6 review](Documents/Sprint_6/Sprintti6_katselmointiraportti.md)
- [Statistical code-analysis report](Documents/Tilastotietojen%20dokumentaatio.pdf)
- [Acceptance-test plan](Documents/docs/Hyv%C3%A4ksymistestisuunnitelma%20%281%29.pdf)

## 10. Sprint 7 – Quality Assurance

Sprint 7 focused on verifying the application against acceptance criteria, identifying and fixing defects, performing functional and non-functional testing, and improving project documentation.

### Testing activities

The Sprint 7 review reports the following activities:

- Unit and integration testing.
- Bug tracking and retesting.
- Review of Trello user stories and acceptance criteria.
- Static analysis with SonarQube, PMD and SpotBugs.
- Nielsen heuristic evaluation.
- User acceptance testing (UAT).
- Updates to the test plan and technical documentation.

### Functional testing and UAT

The [Sprint 7 UAT results](Documents/docs/UAT_Testing_Sprint7.pdf) show that all four team members marked the ten listed test cases as passed. The cases cover login, invalid credentials, profile editing, administrator user management, teacher course creation and enrolment, student attendance review, language display and acceptable response time.

The [test plan](Documents/docs/Testaussuunnitelma.pdf) describes the scope, resources, environment and functional test cases for the application.

### Heuristic evaluation

The team carried out an evaluation based on Nielsen's ten usability heuristics. The evaluation findings and proposed improvements are recorded in [Heuristic Evaluation Sprint 7](Documents/docs/Heuristic_Evaluation_sprint7.xlsx).

### Defects and improvements

The Sprint 7 review describes fixes and improvements including:

- Adding a missing last-name field to administrator user creation.
- Preventing duplicate student enrolment in a course.
- Adjusting the administrator logout button.
- Improving automatic attendance-percentage updates.
- Changing the language-switch button colour.
- Improving the warning shown for invalid login credentials.

The review also describes updates to the product backlog and documentation.

### SonarQube and code quality

The project used SonarQube and SonarScanner for static code analysis. The initial code-duplication result was **8.8%**. After code-quality improvements, duplication was reduced to **2.4%**, which is below the project's 3.0% target.

The project also addressed several findings recorded in the existing README:

- A hard-coded default password hash was removed and is now supplied through the `DEFAULT_PASSWORD_HASH` environment variable (SonarQube issue S2068).
- `printStackTrace()` and `System.err.println(...)` calls in `LessonDao`, `AttendanceDao` and `CourseDao` were replaced with `java.util.logging.Logger`.
- The email-validation regular expression was updated with possessive quantifiers to reduce unnecessary backtracking and the risk of regular-expression denial of service (ReDoS).

The repository includes an earlier statistical analysis report. Its figures represent an earlier analysis snapshot; the **2.4% duplication figure is the current result confirmed by the project team**. If available, add an up-to-date SonarQube screenshot or exported report to the repository as evidence.
### Performance testing

JMeter performance testing was not carried out. It was optional and was not completed as part of the project.

### Usability findings recorded by heuristic evaluation

During Sprint 7, all team members conducted usability evaluations and functional testing of the Classroom Attendance System. Several usability and functional issues were identified across the login, administrator and teacher interfaces.

The following table summarizes all issues identified during testing, including improvements implemented by team members and issues selected for further correction.

| No. | Page / component | Issue identified | Proposed improvement | Status in earlier evaluation |
|---:|---|---|---|---|
| 1 | Login page (H1-5, H1-8) | No error message was displayed when an incorrect email or password was entered. | Display a clear message when login credentials are incorrect. | Fix pending |
| 2 | Admin – Add New User (H1-3) | The form cleared previously entered information when an already registered email was submitted. | Preserve entered information and highlight the email field when a duplicate email is detected. | Fix pending |
| 3 | Admin – Add New User | The form did not contain a Last Name field. | Check the requirements and add the field if required. | Requirements to be checked |
| 4 | TeacherCoursePage (H1-9) | Students already enrolled in a course were still displayed when the teacher added students. | Filter out enrolled students and prevent duplicate enrolment. | Fix pending |
| 5 | Logout button (H1-4) | The Logout button used a smaller font than other buttons. | Increase the font size for visual consistency. | Fix pending |
| 6 | Language selection | Language options were not fully visible in fullscreen mode. | Add scrolling to the language selection menu. | Fixed |
| 7 | Admin – User list | Newly created users appeared in an incorrect position. | Correct the ordering of the user list. | Fixed |
| 8 | Teacher page | Some interface elements had inconsistent or insufficient styling. | Improve styling consistency. | Fixed |

### Summary of sprint 7 fixes and improvements
The Sprint 7 evaluation resulted in five usability and functional findings from the individual evaluation and three additional improvements implemented by team members.

The completed improvements addressed language selection, administrator user list ordering and teacher interface styling.

The remaining identified issues were documented for further correction and verification. Their status will be updated after implementation and retesting.

### Specification and architecture changes

The Sprint 7 review describes the work as improvements to existing UI behaviour, usability and functionality. No major change to the overall application architecture is described in the supplied Sprint 7 report.

### Sprint 7 documents

- [Sprint 7 plan](Documents/Sprint_7/Sprintti7_suunnitelma.md)
- [Sprint 7 review](Documents/Sprint_7/Sprintti7_katselmointiraportti.md)
- [Test plan](Documents/docs/Testaussuunnitelma.pdf)
- [UAT results](Documents/docs/UAT_Testing_Sprint7.pdf)
- [Heuristic evaluation workbook](Documents/docs/Heuristic_Evaluation_sprint7.xlsx)
- [Statistical code-analysis report](Documents/Tilastotietojen%20dokumentaatio.pdf)

## 11. Sprint 8 – Documentation and Finalisation

Sprint 8 focused on completing the Classroom Attendance System project documentation and preparing the repository for final submission.

The main tasks included:
- Updating and finalising the main README file.
- Documenting all eight sprints, including planning and review reports.
- Completing the technical documentation and system architecture description.
- Creating the `User_Manual.md`.
- Documenting application setup, startup, and testing instructions.
- Reviewing the GitHub repository structure and documentation links.
- Preparing the project PowerPoint presentation.

### Sprint 8 Results

The README was updated with missing project information and documentation links. The missing Sprint 1–4 planning and review files were added to the repository, and the user manual was created. Technical documentation and application instructions were also completed.

The team also worked on preparing a PowerPoint presentation introducing the project.

### API documentation

API documentation is not applicable to the current application architecture. Classroom Attendance System is a JavaFX desktop application that connects directly to MariaDB; it does not expose an HTTP API.

### Sprint 8 documents

- [Sprint 8 plan](Documents/Sprint_8/Sprintti8_suunnitelma.md)
- [Sprint 8 review](Documents/Sprint_8/Sprintti8_katselmointiraportti.md)

The Sprint 8 planning and review files currently contain only limited information. Update them with the actual work completed during this sprint before submission. The review file currently records 25 hours for each team member (100 team hours in total), but does not yet describe the completed work or sprint results.

## 12. How to Run the Project 

### Prerequisites

- JDK 21.
- Maven 3.9 or newer.
- Git.
- Access to a MariaDB database.
- Metropolia VPN access if the configured shared database requires it.
- A desktop environment capable of running JavaFX.

### Clone the repository

```bash
git clone https://github.com/Andrei1033/-Ohjelmistotuotantoprojekti-1-TX00EY27-3012.git
cd -Ohjelmistotuotantoprojekti-1-TX00EY27-3012/Classroom_Attendance_System
```

### Choose a database connection

The application can be run with either the shared Metropolia database or a local MariaDB database.

#### Option 1 – Use the shared cloud database (default)

This is the default and simplest option.

1. Connect to the Metropolia VPN.
2. Use the application's existing database configuration. No local database import or manual `.properties` configuration should be necessary when the supplied default configuration is valid.
3. Start the application using the run instructions below.

#### Test users

email: AmirDirin@metropolia.fi
password: aaa
role: teacher

email: AaroHaavisto@metropolia.fi
password: 1234
role: Student

email: admin1@school.edu
password: 1234567890
role: admin

The shared database can be accessed through [Metropolia phpMyAdmin](https://users.metropolia.fi/phpMyAdmin/index.php?route=/database/export&db=andreits). Access requires the appropriate Metropolia account, VPN connection and database permissions.

#### Option 2 – Use a local MariaDB database

1. Install and start MariaDB locally.
2. Create a local database and import the project's SQL schema and sample data:
   [SQL schema](Documents/docs/Classroom_Attendance_System.sql).
3. Edit `src/main/resources/database.properties` so that the database URL, username and password point to the local MariaDB instance.
4. Save the configuration and run the application.

The SQL file currently present in the supplied repository archive is an older version. Replace it with the updated schema before relying on it for a fresh local installation. Back up any existing database before importing a schema, and inspect SQL statements before execution because a database dump may drop and recreate a database.

**Security:** Never commit real database passwords or other credentials to Git. Use a local configuration file and keep secrets out of the repository.
### Build and test

From `Classroom_Attendance_System`:

```bash
mvn clean test
mvn clean package
```

The Maven Shade Plugin creates an executable JAR:

```text
target/Classroom_Attendance_System.jar
```

### Run the desktop application

```bash
mvn javafx:run
```

Alternatively:

```bash
java -jar target/Classroom_Attendance_System.jar
```

The application opens a JavaFX login window. A working database connection is required for login and database-backed features.

## 13. Run with published Docker image

Docker can run this JavaFX desktop application, but the container cannot open a window directly on the host desktop. An X11-compatible display server must be running on the host.

### Windows

1. Install and start **VcXsrv** (or Xming).
2. Start VcXsrv with **Disable access control** enabled, and allow it through Windows Defender Firewall for private networks.
3. In PowerShell, find the host address and pull the image:

```powershell
docker pull andrei1033/classroom_attendance_system:latest
```

Docker Desktop commonly exposes the Windows host as `host.docker.internal`. Team members have reported both of these working, depending on the published image and Docker configuration:

Default entrypoint:

```powershell
docker run --rm -e DISPLAY=host.docker.internal:0 andrei1033/classroom_attendance_system:latest
```

Or if default entrypoint fails, override it to run the JAR directly:

```powershell
docker run --rm -e DISPLAY=host.docker.internal:0 --entrypoint java andrei1033/classroom_attendance_system:latest -jar /app/app.jar
```


### Run with Kubernetes (local Minikube)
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

If Docker cannot connect to VcXsrv/Xming, try `-e DISPLAY=127.0.0.1:0` or configure Docker Desktop networking for host access.

### macOS "not tested" note

Install and start XQuartz, enable **Allow connections from network clients** in XQuartz settings, restart it, and allow Docker to connect:

```bash
xhost +127.0.0.1
IP=$(ipconfig getifaddr en0)
xhost +"$IP"
docker run --rm -e DISPLAY="$IP:0" andrei1033/classroom_attendance_system:latest
```

### Linux "not tested" note

Use the host X11 socket and allow Docker to connect to the display:

```bash
xhost +local:docker
docker run --rm -e DISPLAY=:0 -v /tmp/.X11-unix:/tmp/.X11-unix andrei1033/classroom_attendance_system:latest
```

### Database configuration

Connect the host to the Metropolia VPN if using earlier mentioned public image.

### Database test users

email: AmirDirin@metropolia.fi
password: aaa
role: teacher

email: AaroHaavisto@metropolia.fi
password: 1234
role: Student

email: admin1@school.edu
password: 1234567890
role: admin

## 14. Testing Instructions

### Run automated tests

From `Classroom_Attendance_System`:

```bash
mvn clean test
```

The project uses JUnit 5, Mockito, TestFX and H2. The test database configuration is intended to use an in-memory H2 database, so the automated tests should not require the shared MariaDB server when configured as described in the project.

### View test results and coverage

Maven Surefire test reports:

```text
target/surefire-reports/
```

JaCoCo HTML coverage report:

```text
target/site/jacoco/index.html
```

JaCoCo execution data:

```text
target/jacoco.exec
```

### Database verification

A MariaDB CRUD verification transcript is available at [CRUD database test results](Documents/SQLKaaviot/crud%20db%20test%20result.txt). It records create, read and update checks for users, courses, course enrolments and lessons, along with related database constraints. Review the transcript for the full set of operations and outcomes.

Run database tests against a dedicated test database or disposable dataset, not a shared production database.

### Performance testing

The test plan discusses performance goals, but no JMeter test plan or result report was found in the supplied repository archive. Add instructions here if JMeter tests were actually created and run.

## 15. Repository Structure

The main repository structure is:

```text
repository-root/
├── README.md
├── Documents/
│   ├── Kaaviot/                  # Architecture and UML diagrams
│   ├── Sprint_1/                 # Sprint 1 plan and review
│   ├── Sprint_2/                 # Sprint 2 plan and review
│   ├── Sprint_3/                 # Sprint 3 plan and review
│   ├── Sprint_4/                 # Sprint 4 plan and review
│   ├── Sprint_5/                 # Sprint 5 plan and review
│   ├── Sprint_6/                 # Sprint 6 plan and review
│   ├── Sprint_7/                 # Sprint 7 plan and review
│   ├── Sprint_8/                 # Sprint 8 plan and review
│   ├── SQL_schema-&-SQL_Tests/   # Database schema and CRUD test results
│   ├── docs/                     # Test plans & results and design documents
│   ├── Projekti Suunitelma.pdf   # Project plan
│   ├── Visio.pdf                 # Product vision
│   └── Tilastotietojen dokumentaatio.pdf
└── Classroom_Attendance_System/
    ├── src/
    │   ├── main/
    │   │   ├── java/             # Application source code
    │   │   └── resources/        # Properties, styles and configuration
    │   └── test/                 # Automated tests and test resources
    ├── k8s/                      # Kubernetes manifests and config example
    ├── Dockerfile                # Container build instructions
    ├── Jenkinsfile               # Jenkins CI pipeline
    ├── pom.xml                   # Maven project and dependencies
    └── sonar-project.properties  # SonarQube project configuration
```

The main Java packages include:

- `View`: JavaFX screens.
- `Controller`: UI event handling and application flow.
- `Model`: application data models.
- `DaoElements`: database access operations.
- `Database`: database connection support.
- `Localisation`: language and translation support.

## 15. Authors

**SEP1 Team 3**

| Team member | Project role |
|---|---|
| Khaled Marai | Project team member; individual responsibility varied by sprint |
| Aaro Haavisto | Project team member; individual responsibility varied by sprint |
| Andrei Tsizikov | Project team member; individual responsibility varied by sprint |
| Sidiiq Mohamed | Project team member; individual responsibility varied by sprint |

**Course:** TX00EY27 – Software Production Project 1  
**Semester:** Spring 2026

---

## Additional Project Documentation

- [Project plan](Documents/Projekti%20Suunitelma.pdf)
- [Product vision](Documents/Visio.pdf)
- [Architecture and design documents](Documents/docs/)
- [Sprint reports](Documents/)
- [Translation sheet](Documents/classroom_attendance_app_translation_sheet.pdf)
