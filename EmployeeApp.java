package employeeapp;

import java.sql.*;
import java.util.Scanner;

public class EmployeeApp {
    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection();
             Scanner sc = new Scanner(System.in)) {

            int choice = 0;
            do {
                System.out.println("\n==== Employee Database App ====");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                String choiceInput = sc.nextLine();
                try {
                    choice = Integer.parseInt(choiceInput);
                } catch (NumberFormatException e) {
                    System.out.println("❌ Invalid choice! Enter a number.");
                    continue;
                }

                switch (choice) {
                    case 1 -> addEmployee(con, sc);
                    case 2 -> viewEmployees(con);
                    case 3 -> updateEmployee(con, sc);
                    case 4 -> deleteEmployee(con, sc);
                    case 5 -> System.out.println("Exiting...");
                    default -> System.out.println("❌ Invalid choice!");
                }
            } while (choice != 5);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void addEmployee(Connection con, Scanner sc) throws SQLException {
        String sql = "INSERT INTO employees(name, department, salary) VALUES (?, ?, ?)";
        try (PreparedStatement pst = con.prepareStatement(sql)) {

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary;
            try {
                salary = Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid salary! Please enter a number.");
                return;
            }

            pst.setString(1, name);
            pst.setString(2, dept);
            pst.setDouble(3, salary);
            pst.executeUpdate();

            System.out.println("✅ Employee Added Successfully!");
        }
    }

    private static void viewEmployees(Connection con) throws SQLException {
        String sql = "SELECT * FROM employees";
        try (PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            System.out.println("\n--- Employee Records ---");
            while (rs.next()) {
                System.out.printf("ID:%d | Name:%s | Dept:%s | Salary:%.2f%n",
                        rs.getInt("id"), rs.getString("name"),
                        rs.getString("department"), rs.getDouble("salary"));
            }
        }
    }

    private static void updateEmployee(Connection con, Scanner sc) throws SQLException {
        String sql = "UPDATE employees SET name=?, department=?, salary=? WHERE id=?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {

            System.out.print("Enter Employee ID to Update: ");
            int id;
            try {
                id = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid ID! Enter a number.");
                return;
            }

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter New Salary: ");
            double salary;
            try {
                salary = Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid salary! Please enter a number.");
                return;
            }

            pst.setString(1, name);
            pst.setString(2, dept);
            pst.setDouble(3, salary);
            pst.setInt(4, id);

            int rows = pst.executeUpdate();
            if (rows > 0) System.out.println("✅ Employee Updated Successfully!");
            else System.out.println("❌ Employee Not Found!");
        }
    }

    private static void deleteEmployee(Connection con, Scanner sc) throws SQLException {
        String sql = "DELETE FROM employees WHERE id=?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {

            System.out.print("Enter Employee ID to Delete: ");
            int id;
            try {
                id = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid ID! Enter a number.");
                return;
            }

            pst.setInt(1, id);
            int rows = pst.executeUpdate();
            if (rows > 0) System.out.println("✅ Employee Deleted Successfully!");
            else System.out.println("❌ Employee Not Found!");
        }
    }
}