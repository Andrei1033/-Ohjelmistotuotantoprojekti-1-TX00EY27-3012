package com.example.app.Controller;

import com.example.app.DaoElements.AdminDao;
import com.example.app.Localisation.i18n;
import com.example.app.Model.Admin;
import com.example.app.Model.LoginComponents.Role;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AdminController {
    private final ObservableList<Admin> users = FXCollections.observableArrayList();
    private final AdminDao adminDao;
    private String databaseError;
    private int nextId;

    public AdminController() {
        this(new AdminDao());
    }

    AdminController(AdminDao adminDao) {
        this.adminDao = adminDao;
        try {
            users.addAll(adminDao.findAll());
        }
        catch (RuntimeException exception) {
            databaseError = exception.getMessage();
        }
        sortUsersByRole();
        nextId = users.stream().mapToInt(Admin::getId).max().orElse(0) + 1;
    }

    public ObservableList<Admin> getUsers() {
        return users;
    }

    public ObservableList<Admin> filterUsers(Role role, String search, String course) {
        String query = search == null ? "" : search.trim().toLowerCase(Locale.ROOT);
        String selectedCourse = isAllCoursesOption(course) ? "" : course.trim();

        return users.filtered(user -> {
            boolean matchesRole = role == null || user.getRole() == role;
            boolean matchesCourse = selectedCourse.isEmpty() || user.getCourses().contains(selectedCourse);

            if (query.isEmpty()) {
                return matchesRole && matchesCourse;
            }

            String lowerName = user.getName().toLowerCase(Locale.ROOT);
            boolean matchesName = lowerName.startsWith(query);
            for (String part : lowerName.split("\\s+")) {
                if (part.startsWith(query)) {
                    matchesName = true;
                    break;
                }
            }

            return matchesRole && matchesName && matchesCourse;
        });
    }

    private boolean isAllCoursesOption(String course) {
        return course == null || course.trim().equalsIgnoreCase(i18n.t("app.all"))
                || course.trim().equalsIgnoreCase("Kaikki");
    }

    public Set<String> getCourses() {
        Set<String> courses = new LinkedHashSet<>();
        users.forEach(user -> {
            if (!user.getCourses().equals("—")) {
                for (String course : user.getCourses().split(",\\s*")) {
                    courses.add(course);
                }
            }
        });
        return courses;
    }

    public String getDatabaseError() {
        return databaseError;
    }

    public Admin addUser(String name, String email, Role role, String courses) {
        return addUser(name, email, role, courses, null);
    }

    public Admin addUser(String name, String email, Role role, String courses, String password) {
        String[] nameParts = splitName(name);
        return addUser(nameParts[0], nameParts[1], email, role, courses, password);
    }

    public Admin addUser(String firstName, String lastName, String email, Role role, String courses,
            String password) {
        Admin user = password == null
                ? adminDao.insert(firstName, lastName, email, role, courses)
                : adminDao.insert(firstName, lastName, email, role, courses, password);
        users.add(user);
        sortUsersByRole();
        nextId = Math.max(nextId, user.getId() + 1);
        return user;
    }

    public void updateUser(Admin user, String name, String email, Role role, String courses) {
        updateUser(user, name, email, role, courses, null);
    }

    public void updateUser(Admin user, String name, String email, Role role, String courses, String password) {
        String[] nameParts = splitName(name);
        updateUser(user, nameParts[0], nameParts[1], email, role, courses, password);
    }

    public void updateUser(Admin user, String firstName, String lastName, String email, Role role,
            String courses, String password) {
        if (user == null || !users.contains(user)) {
            throw new IllegalArgumentException("Unknown user");
        }
        String name = (firstName + " " + lastName).trim();
        if (password == null) {
            adminDao.update(user, firstName, lastName, email, role, courses);
        }
        else {
            adminDao.update(user, firstName, lastName, email, role, courses, password);
        }
        user.update(name, email, role, courses);
        sortUsersByRole();
    }

    private static String[] splitName(String name) {
        String trimmed = name == null ? "" : name.trim();
        int separator = trimmed.indexOf(' ');
        return separator < 0
                ? new String[]{trimmed, ""}
                : new String[]{trimmed.substring(0, separator), trimmed.substring(separator + 1).trim()};
    }

    public void deleteUser(Admin user) {
        if (user == null || !users.contains(user)) {
            throw new IllegalArgumentException("Unknown user");
        }
        adminDao.delete(user);
        users.remove(user);
    }

    private void sortUsersByRole() {
        users.sort((first, second) -> Integer.compare(roleOrder(first.getRole()), roleOrder(second.getRole())));
    }

    private int roleOrder(Role role) {
        return switch (role) {
            case ADMIN -> 0;
            case TEACHER -> 1;
            case STUDENT -> 2;
        };
    }
}
