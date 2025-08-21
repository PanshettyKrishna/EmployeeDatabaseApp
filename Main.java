package employeeDB;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		EmployeeDBApp dbApp=new EmployeeDBApp();
		
		   while(true) 
		   {
			 
			 System.out.println("--- Employee Database Menu ---");
	         System.out.println("1.Add Employee   \n2.View Employees   \n3.Update Employee   \n4.Delete Employee   \n5.Exit");
	         System.out.println("Enter your choice:");
	         int choice;         
	         if (scan.hasNextInt()) {
	             choice = scan.nextInt();
	             scan.nextLine(); // consume the leftover newline
	         } else {
	             System.out.println("Invalid input! Please enter a number.");
	             scan.nextLine(); // clear the invalid input
	             continue;
	         }
	         
	         switch(choice) 
	         {
	            case 1:
	            	System.out.print("Enter ID:");
                    int id = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter Name:");
                    String name = scan.nextLine();
                    System.out.print("Enter Salary:");
                    double salary = scan.nextDouble();
                    dbApp.addEmployee(id, name, salary);
                    break;
                    
                case 2:
                    dbApp.viewEmployees();
                    break;
                    
                case 3:
                    System.out.print("Enter Employee ID to update:");
                    int updateId = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter new name:");
                    String newName = scan.nextLine();
                    System.out.print("Enter new salary:");
                    double newSalary = scan.nextDouble();
                    dbApp.updateEmployee(updateId, newName, newSalary);
                    break;
                    
                case 4:
                    System.out.print("Enter Employee ID to delete:");
                    int delId = scan.nextInt();
                    dbApp.deleteEmployee(delId);
                    break;

                case 5:
                    System.out.println("End of the Program...Thank you!!!");
                    scan.close();
                    return;

                default:
                    System.out.println("Invalid choice!Enter the Valid choice..");
	         }
		 }

	}

}
