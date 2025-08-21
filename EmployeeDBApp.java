package employeeDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EmployeeDBApp {

	private Connection con;

	public EmployeeDBApp() {
		super();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/employeeDB","root","root");
		} 
		catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	// Add Employee
    public void addEmployee(int id, String name, double salary) {
        String query = "INSERT INTO employees (id, name, salary) VALUES (?, ?, ?)"; 
        try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, salary);
            ps.executeUpdate();
            System.out.println("Employee Added Successfully!");		
		} 
        catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    // View Employees
    public void viewEmployees() {
        String query = "SELECT * FROM employees";
        try {
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery(query);
            System.out.println("--- Employee Records ---");
            while (rs.next()) 
            {
                System.out.println("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Salary: " + rs.getDouble("salary"));
            }
		} 
        catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}    
    }
    
    // Update Employee
    public void updateEmployee(int id, String newName, double newSalary) {
        try {
            String checkQuery = "SELECT * FROM employees WHERE id = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setInt(1, id);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) 
            {
                String updateQuery = "UPDATE employees SET name = ?, salary = ? WHERE id = ?";
                PreparedStatement pstmt = con.prepareStatement(updateQuery);
                pstmt.setString(1, newName);
                pstmt.setDouble(2, newSalary);
                pstmt.setInt(3, id);

                pstmt.executeUpdate();
                System.out.println("Employee Updated Successfully!");
            }
            else 
            { 
                System.out.println("Employee with ID " + id + " not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
//    public void updateEmployee(int id, double newSalary) {
//        String query = "UPDATE employees SET salary=? WHERE id=?";
//        try {
//			PreparedStatement ps=con.prepareStatement(query);
//			ps.setDouble(1, newSalary);
//            ps.setInt(2, id);
//            int rows = ps.executeUpdate();
//            if (rows > 0) 
//            {
//                System.out.println("Employee updated successfully!");
//            } 
//            else 
//            {
//                System.out.println("Employee not found!");
//            }
//		} 
//        catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}        
//    }
//    
    
 // Delete Employee
    public void deleteEmployee(int id) {
        String query = "DELETE FROM employees WHERE id=?";
        try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) 
            {
                System.out.println("Employee Deleted Successfully!");
            } 
            else 
            {
                System.out.println("Employee not found!");
            }
		} 
        catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

		
}
