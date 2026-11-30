package com.example.app.Controller;

import static org.junit.jupiter.api.Assertions.*;

import com.example.app.DaoElements.AdminDao;
import com.example.app.Model.Admin;
import com.example.app.Model.LoginComponents.Role;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class AdminControllerTest {
    @Test
    void loadsUsersAndCalculatesNextIdFromDao() {
        Admin student = student();
        Admin teacher = teacher();
        Admin admin = new Admin(10, "Grace Admin", "grace@example.com", Role.ADMIN, "—");
        AdminController controller = new AdminController(new StubAdminDao(List.of(student, teacher, admin)));

        assertSame(admin, controller.getUsers().get(0));
        assertSame(teacher, controller.getUsers().get(1));
        assertSame(student, controller.getUsers().get(2));
        assertNull(controller.getDatabaseError());
    }

    @Test
    void storesDistinctCoursesAndExcludesPlaceholder() {
        AdminController controller = new AdminController(
                new StubAdminDao(List.of(student(), new Admin(12, "No Course", "none@example.com", Role.ADMIN, "—"),
                        new Admin(15, "Another Student", "another@example.com", Role.STUDENT, "Physics, Chemistry"))));

        assertEquals(Set.of("Mathematics", "Physics", "Chemistry"), controller.getCourses());
    }

    @Test
    void filtersByRoleCaseInsensitiveSearchAndCourse() {
        Admin student = student();
        Admin teacher = teacher();
        AdminController controller = new AdminController(new StubAdminDao(List.of(student, teacher)));

        assertSingleMatch(student, controller.filterUsers(Role.STUDENT, "  ADA  ", "Kaikki"));
        assertSingleMatch(student, controller.filterUsers(null, "EXAMPLE.COM", "Physics"));
        assertSingleMatch(teacher, controller.filterUsers(Role.TEACHER, null, "Programming"));
    }

    @Test
    void treatsNullAndAllCourseAsNoFilter() {
        AdminController controller = controllerWithUsers();

        assertEquals(controller.getUsers(), controller.filterUsers(null, null, null));
        assertEquals(controller.getUsers(), controller.filterUsers(null, "", "Kaikki"));
        assertTrue(controller.filterUsers(null, null, "Missing").isEmpty());
    }

    @Test
    void addUserDelegatesToDaoAndAddsReturnedUser() {
        StubAdminDao dao = new StubAdminDao(List.of(student(), teacher()));
        Admin added = new Admin(20, "Katherine Johnson", "katherine@example.com", Role.STUDENT, "Physics");
        dao.insertedUser = added;
        AdminController controller = new AdminController(dao);

        assertSame(added, controller.addUser("Katherine Johnson", "katherine@example.com", Role.STUDENT, "Physics"));
        assertEquals(List.of("Katherine Johnson|katherine@example.com|STUDENT|Physics"), dao.insertCalls);
        assertTrue(controller.getUsers().contains(added));
        assertEquals(List.of(Role.TEACHER, Role.STUDENT, Role.STUDENT),
                controller.getUsers().stream().map(Admin::getRole).toList());
    }

    @Test
    void addingAdminPlacesUserBeforeTeachersAndStudents() {
        StubAdminDao dao = new StubAdminDao(List.of(student(), teacher()));
        Admin addedAdmin = new Admin(20, "Grace Admin", "grace@example.com", Role.ADMIN, "—");
        dao.insertedUser = addedAdmin;
        AdminController controller = new AdminController(dao);

        controller.addUser("Grace Admin", "grace@example.com", Role.ADMIN, "—");

        assertEquals(List.of(Role.ADMIN, Role.TEACHER, Role.STUDENT),
                controller.getUsers().stream().map(Admin::getRole).toList());
    }

    @Test
    void updateUserDelegatesToDaoAndUpdatesTheObservableUser() {
        Admin user = student();
        StubAdminDao dao = new StubAdminDao(List.of(user));
        AdminController controller = new AdminController(dao);

        controller.updateUser(user, "Ada Byron", "byron@example.com", Role.TEACHER, "Programming");

        assertEquals("Ada Byron", user.getName());
        assertEquals("byron@example.com", user.getEmail());
        assertEquals(Role.TEACHER, user.getRole());
        assertEquals("Programming", user.getCourses());
        assertEquals(List.of("4|Ada Byron|byron@example.com|TEACHER|Programming"), dao.updateCalls);
        assertEquals(Role.TEACHER, controller.getUsers().getLast().getRole());
    }

    @Test
    void deleteUserDelegatesToDaoAndRemovesTheUser() {
        Admin user = student();
        StubAdminDao dao = new StubAdminDao(List.of(user, teacher()));
        AdminController controller = new AdminController(dao);

        controller.deleteUser(user);

        assertFalse(controller.getUsers().contains(user));
        assertEquals(List.of("4"), dao.deleteCalls);
    }

    @Test
    void rejectsNullAndUnknownUsersBeforeCallingDao() {
        StubAdminDao dao = new StubAdminDao(List.of(student()));
        AdminController controller = new AdminController(dao);
        Admin unknown = new Admin(99, "Unknown User", "unknown@example.com", Role.ADMIN, "—");

        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> controller.updateUser(null, "Name", "name@example.com", Role.STUDENT, "—")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> controller.updateUser(unknown, "Name", "name@example.com", Role.STUDENT, "—")));
        assertTrue(dao.updateCalls.isEmpty());
        assertTrue(dao.deleteCalls.isEmpty());
    }

    @Test
    void exposesDatabaseErrorWhenInitialLoadFails() {
        AdminController controller = new AdminController(new StubAdminDao(new IllegalStateException("database down")));

        assertEquals("database down", controller.getDatabaseError());
        assertTrue(controller.getUsers().isEmpty());
    }

    private static AdminController controllerWithUsers() {
        return new AdminController(new StubAdminDao(List.of(student(), teacher())));
    }

    private static void assertSingleMatch(Admin expected, List<Admin> actual) {
        assertEquals(1, actual.size());
        assertSame(expected, actual.get(0));
    }

    private static Admin student() {
        return new Admin(4, "Ada Lovelace", "ada@example.com", Role.STUDENT, "Mathematics, Physics");
    }

    private static Admin teacher() {
        return new Admin(9, "Grace Hopper", "grace@example.com", Role.TEACHER, "Programming");
    }

    private static final class StubAdminDao extends AdminDao {
        private final List<Admin> users;
        private final RuntimeException loadException;
        private Admin insertedUser;
        private final List<String> insertCalls = new java.util.ArrayList<>();
        private final List<String> updateCalls = new java.util.ArrayList<>();
        private final List<String> deleteCalls = new java.util.ArrayList<>();

        private StubAdminDao(List<Admin> users) {
            this.users = users;
            this.loadException = null;
        }

        private StubAdminDao(RuntimeException loadException) {
            this.users = List.of();
            this.loadException = loadException;
        }

        @Override
        public List<Admin> findAll() {
            if (loadException != null) {
                throw loadException;
            }
            return users;
        }

        @Override
        public Admin insert(String name, String email, Role role, String courses) {
            insertCalls.add(name + "|" + email + "|" + role + "|" + courses);
            return insertedUser;
        }

        @Override
        public Admin insert(String firstName, String lastName, String email, Role role, String courses) {
            insertCalls.add(firstName + " " + lastName + "|" + email + "|" + role + "|" + courses);
            return insertedUser;
        }

        @Override
        public void update(Admin user, String name, String email, Role role, String courses) {
            updateCalls.add(user.getId() + "|" + name + "|" + email + "|" + role + "|" + courses);
        }

        @Override
        public void update(Admin user, String firstName, String lastName, String email, Role role,
                String courses) {
            updateCalls.add(user.getId() + "|" + firstName + " " + lastName + "|" + email
                    + "|" + role + "|" + courses);
        }

        @Override
        public void delete(Admin user) {
            deleteCalls.add(String.valueOf(user.getId()));
        }
    }
}
