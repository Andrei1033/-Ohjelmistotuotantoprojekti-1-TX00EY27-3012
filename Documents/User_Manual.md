# Classroom Attendance System – User Manual

> **Draft example user manual**
>
> This manual is based on the application's source code and the project documentation available at the time it was written. Before submitting it as final user documentation, the team should compare every instruction with the final running application, update any changed labels or workflows, and add screenshots from the actual application.

## 1. Introduction

Classroom Attendance System is a JavaFX desktop application for managing course attendance. It provides separate functions for students, teachers and administrators.

- **Students** can view their courses and review attendance records and attendance percentages.
- **Teachers** can create and manage courses, add students to courses, start lessons, record attendance and review attendance information.
- **Administrators** can create, edit, filter and manage user accounts.

The application stores its information in a MariaDB database. An active database connection is required to log in and use database-backed functions.

## 2. Starting the application

Follow the installation and database instructions in the main repository README before starting the application.

The application can be used with either:

1. The shared Metropolia database, after connecting to the Metropolia VPN and using the supplied default database configuration; or
2. A local MariaDB database, after importing the project SQL schema and configuring `database.properties`.

Start the application from the `Classroom_Attendance_System` directory with:

```bash
mvn javafx:run
```

When the application starts, the login window is displayed.

## 3. Selecting the interface language

The application provides five interface languages:

- Finnish
- English
- Russian
- Japanese
- Arabic

1. Open the language dropdown on the login window.
2. Select the language you want to use.
3. The login interface changes to the selected language.
4. After logging in, the language can also be changed from the language selector available in the role-specific interface.

Arabic uses a right-to-left (RTL) layout in the supported interface areas.

## 4. Logging in

1. Enter your registered email address.
2. Enter your password.
3. Select **Log in** (the exact button wording depends on the selected language).
4. The application opens the interface associated with your account role.

The available role interfaces are:

- Student
- Teacher
- Administrator

If login fails, check that the email and password are correct and that the application can connect to the configured database. If the problem continues, contact the system administrator.

> The project repository does not document default user credentials. Use an account created by the administrator or credentials supplied by the course/project team. Do not publish real passwords in this manual.

## 5. Student functions

### 5.1 Viewing courses

After a student logs in, the student start page displays the courses associated with the student's account.

1. Find the course you want to inspect.
2. Select the course card.
3. The course attendance view opens.

The course card can display the course code, course name, lesson count and an attendance summary.

### 5.2 Viewing attendance records

The course attendance view displays the student's attendance records for that course.

The view includes information such as:

- Lesson date.
- Lesson topic.
- Attendance status.
- A summary of present, late and absent records.
- An attendance percentage.

The application uses attendance statuses including **Present**, **Late**, **Absent** and **Excused** in its attendance data. The student view groups absent and excused records together in its absent summary.

Students use this view to review their recorded attendance. Attendance is recorded by teachers; the student interface does not provide a control for marking one's own attendance.

### 5.3 Returning to the course list

Use the **Back** control in the attendance view to return to the student start page.

## 6. Teacher functions

### 6.1 Viewing courses

After a teacher logs in, the teacher start page displays the courses assigned to that teacher.

Select a course to open its course page.

### 6.2 Creating a course

1. On the teacher start page, select **New Course**.
2. Enter the course name.
3. Enter the course code, if required.
4. Save the course.

The new course should appear in the teacher's course list after it has been created successfully.

### 6.3 Editing a course

1. Open the course from the teacher start page.
2. Select **Edit Course**.
3. Change the course name or course code.
4. Save the changes.

### 6.4 Adding students to a course

1. Open the relevant course.
2. Select **Add Student**.
3. Search for students in the available list.
4. Select the students to enrol.
5. Confirm/save the selection.

Only students not already enrolled should be available for adding. Check the final application behaviour because this workflow has been subject to usability fixes.

### 6.5 Starting a lesson and recording attendance

1. Open the course.
2. Select **Start Lesson**.
3. The attendance screen displays the students enrolled in the course.
4. For each student, select the appropriate attendance status:
   - **Present**
   - **Late**
   - **Absent**
5. Use the student search field if you need to find a particular student.
6. Review the attendance counts displayed on the page.
7. Select **Save and Finish** to save the attendance and finish the lesson.

The teacher attendance screen provides controls for Present, Late and Absent. The data model also includes Excused attendance records; confirm how excused status is entered in the final application before documenting it as a teacher action.

### 6.6 Reviewing attendance

Use the attendance-related course functions to review recorded lesson attendance and student attendance information. The exact available filters and editing controls may depend on the final version of the application.

## 7. Administrator functions

### 7.1 Viewing and filtering users

After an administrator logs in, the administrator page displays user accounts.

The administrator can:

- View all users.
- Filter users by role (administrator, teacher or student).
- Search for users by name.
- Use the course filter where available.
- Open a user's edit control.

### 7.2 Creating a user

1. Select **Add User**.
2. Enter the user's first name and last name.
3. Enter the user's email address.
4. Select the user's role.
5. Assign courses if applicable to the selected role.
6. Enter a password and confirm it.
7. Save the new user.

Use a unique email address. The application validates required fields and password confirmation.

### 7.3 Editing a user

1. Find the user in the administrator list.
2. Select the edit control on that user's row.
3. Update the relevant account details, role or course assignments.
4. Save the changes.

When changing a password, follow the password fields and validation messages in the dialog.

### 7.4 Deleting a user

If the delete action is available for the selected user:

1. Open the user's edit dialog.
2. Select **Delete**.
3. Read the confirmation dialog carefully.
4. Confirm only if the account should be deleted.

Deleting an account may affect related application data. Confirm the consequences before deleting real users.

## 8. Editing your own profile

The user profile area is available from the role-specific interface.

1. Select the user/profile area.
2. Edit the available profile details.
3. Select **Save**.
4. If changing your password, provide the current password and enter/confirm the new password as requested.

The application validates required fields, email format, duplicate email addresses and password requirements. Follow any error message shown in the profile window.

## 9. Logging out

Select **Logout** to end the current session and return to the login screen.

If you are using a shared computer, always log out after finishing your work.

## 10. Troubleshooting

| Problem | What to check |
|---|---|
| The application does not start | Confirm that JDK 21 and Maven are installed and that the project was started from the correct directory. |
| Login fails | Check the email address, password and database connection. |
| The shared database is unavailable | Connect to the Metropolia VPN and verify that the supplied database configuration is available. |
| Local database connection fails | Check that MariaDB is running and that the database URL, username, password and database name in `database.properties` are correct. |
| Courses or users are not displayed | Check that the signed-in account has the correct role and assignments, and that the database contains the expected records. |
| Text appears incorrectly in a language | Select the language again and report the affected screen and language to the project team. For Arabic, also check the right-to-left layout. |

For setup and database configuration details, see the main [README](../README.md).

## 11. Data and account security

- Do not share your password with other users.
- Do not publish database credentials in GitHub or screenshots.
- Use only the account assigned to you.
- Administrators should verify user details before creating, editing or deleting accounts.
- Log out when using a shared computer.

## 12. Known limitations and items to verify before final release

The following points should be checked against the final application before this manual is approved:

1. Add screenshots of the login window, student start page, student attendance view, teacher course page, teacher attendance screen and administrator page.
2. Confirm the exact translated button labels in all five languages.
3. Confirm whether the teacher can create an Excused attendance status in the final UI.
4. Confirm the exact controls for editing historical attendance records.
5. Confirm whether any profile fields or password rules have changed.
6. Confirm the final behaviour of course filtering and student enrolment.
7. Test all instructions with a student, teacher and administrator account.
8. Add the date/version of the final user manual.

---

**Document status:** Draft example – requires a final walkthrough of the running application and screenshots before submission.
