package School_managment_system;

import java.sql.*;
import java.util.Scanner;

public class School_managment_system {

    static final String DB_URL = "jdbc:mysql://localhost:3306/school_management_system1?useSSL=false&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASS = "dbms";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {

            while (true) {
                System.out.println("\n===== SCHOOL MANAGEMENT SYSTEM =====");
                System.out.println("1. View Students");
                System.out.println("2. View Teachers");
                System.out.println("3. View Courses");
                System.out.println("4. Add Student");
                System.out.println("5. Update Student");
                System.out.println("6. Delete Student");
                System.out.println("7. Add Teacher");
                System.out.println("8. Update Teacher");
                System.out.println("9. Delete Teacher");
                System.out.println("10. Add Course");
                System.out.println("11. Update Course");
                System.out.println("12. Delete Course");
                System.out.println("13. Exit");

                int ch = sc.nextInt();

                switch (ch) {
                    case 1: viewStudents(conn); break;
                    case 2: viewTeachers(conn); break;
                    case 3: viewCourses(conn); break;
                    case 4: addStudent(conn, sc); break;
                    case 5: updateStudent(conn, sc); break;
                    case 6: deleteStudent(conn, sc); break;
                    case 7: addTeacher(conn, sc); break;
                    case 8: updateTeacher(conn, sc); break;
                    case 9: deleteTeacher(conn, sc); break;
                    case 10: addCourse(conn, sc); break;
                    case 11: updateCourse(conn, sc); break;
                    case 12: deleteCourse(conn, sc); break;
                    case 13: return;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // -------- STUDENTS --------
    static void viewStudents(Connection c) throws Exception {
        ResultSet rs = c.createStatement().executeQuery("SELECT * FROM students");
        while (rs.next())
            System.out.println(rs.getInt(1)+" | "+rs.getString(2)+" | "+rs.getString(3)+" | "+rs.getInt(4));
    }

    static void addStudent(Connection c, Scanner sc) throws Exception {
        System.out.print("ID: "); int id = sc.nextInt();
        System.out.print("Name: "); String name = sc.next();
        System.out.print("Class: "); String cls = sc.next();
        System.out.print("Mark: "); int mark = sc.nextInt();

        PreparedStatement ps = c.prepareStatement(
                "INSERT INTO students VALUES (?, ?, ?, ?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, cls);
        ps.setInt(4, mark);
        ps.executeUpdate();
    }

    static void updateStudent(Connection c, Scanner sc) throws Exception {
        System.out.print("ID: "); int id = sc.nextInt();
        System.out.print("New Mark: "); int mark = sc.nextInt();

        PreparedStatement ps = c.prepareStatement(
                "UPDATE students SET mark=? WHERE student_id=?");
        ps.setInt(1, mark);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    static void deleteStudent(Connection c, Scanner sc) throws Exception {
        System.out.print("ID: "); int id = sc.nextInt();

        PreparedStatement ps = c.prepareStatement(
                "DELETE FROM students WHERE student_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    // -------- TEACHERS --------
    static void viewTeachers(Connection c) throws Exception {
        ResultSet rs = c.createStatement().executeQuery("SELECT * FROM teachers");
        while (rs.next())
            System.out.println(rs.getInt(1)+" | "+rs.getString(2)+" | "+rs.getString(3)+" | "+rs.getDouble(4));
    }

    static void addTeacher(Connection c, Scanner sc) throws Exception {
        System.out.print("ID: "); int id = sc.nextInt();
        System.out.print("Name: "); String name = sc.next();
        System.out.print("Subject: "); String sub = sc.next();
        System.out.print("Salary: "); double sal = sc.nextDouble();

        PreparedStatement ps = c.prepareStatement(
                "INSERT INTO teachers VALUES (?, ?, ?, ?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, sub);
        ps.setDouble(4, sal);
        ps.executeUpdate();
    }

    static void updateTeacher(Connection c, Scanner sc) throws Exception {
        System.out.print("ID: "); int id = sc.nextInt();
        System.out.print("New Salary: "); double sal = sc.nextDouble();

        PreparedStatement ps = c.prepareStatement(
                "UPDATE teachers SET salary=? WHERE teacher_id=?");
        ps.setDouble(1, sal);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    static void deleteTeacher(Connection c, Scanner sc) throws Exception {
        System.out.print("ID: "); int id = sc.nextInt();

        PreparedStatement ps = c.prepareStatement(
                "DELETE FROM teachers WHERE teacher_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    // -------- COURSES --------
    static void viewCourses(Connection c) throws Exception {
        ResultSet rs = c.createStatement().executeQuery("SELECT * FROM courses");
        while (rs.next())
            System.out.println(rs.getInt(1)+" | "+rs.getString(2)+" | "+rs.getString(3)+" | "+rs.getDouble(4));
    }

    static void addCourse(Connection c, Scanner sc) throws Exception {
        System.out.print("ID: "); int id = sc.nextInt();
        System.out.print("Course Name: "); String name = sc.next();
        System.out.print("Duration: "); String dur = sc.next();
        System.out.print("Fees: "); double fees = sc.nextDouble();

        PreparedStatement ps = c.prepareStatement(
                "INSERT INTO courses VALUES (?, ?, ?, ?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, dur);
        ps.setDouble(4, fees);
        ps.executeUpdate();
    }

    static void updateCourse(Connection c, Scanner sc) throws Exception {
        System.out.print("ID: "); int id = sc.nextInt();
        System.out.print("New Fees: "); double fees = sc.nextDouble();

        PreparedStatement ps = c.prepareStatement(
                "UPDATE courses SET fees=? WHERE course_id=?");
        ps.setDouble(1, fees);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    static void deleteCourse(Connection c, Scanner sc) throws Exception {
        System.out.print("ID: "); int id = sc.nextInt();

        PreparedStatement ps = c.prepareStatement(
                "DELETE FROM courses WHERE course_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}