package management;


import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Servies o = new Servies();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT DATABASE MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 : {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Dept: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();
                    o.addStudent(new Student(name, dept, phone, address));
                    break;
                }
                case 2 : {
                    List<Student> students = o.getAllStudents();
                    if (students.isEmpty()) System.out.println("⚠ No records found.");
                    else {
                    	for (Student s : students) {
                    	    System.out.println(s);
                    	}
                    }
                    break;
                }
                case 3 : {
                    System.out.print("Enter Student ID to update: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter New Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter New Address: ");
                    String address = sc.nextLine();
                    o.updateStudent(id, phone, address);
                    break;
                }
                case 4 : {
                    System.out.print("Enter Student ID to delete: ");
                    int id = sc.nextInt();
                    o.deleteStudent(id);
                    break;
                }
                case 5  :{
                    System.out.println("👋 Exiting...");
                    sc.close();
                    return;
                }
                default :{
                	System.out.println("⚠ Invalid choice. Try again.");
                	break;
                }
                
            }
        }
    }
}

