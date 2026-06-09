import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeSystem {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String arg[]) {
        int choice;
        do {
            System.out.println("\n------< Student Grade Management System >------");
			System.out.println("1.Add Student");
			System.out.println("2.Display All Students");
			System.out.println("3.Search Student by ID"); 
			System.out.println("4.Calculate Average Marks");
			System.out.println("5.Exit");
			System.out.println("-------------------------------------------------");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
					addStudent(); 
					break;
                case 2: 
					displayAllStudents(); 
					break;
                case 3: 
					searchStudent(); 
					break;
                case 4: 
					calculateAverage(); 
					break;
                case 5: 
					System.out.println("Exiting from the System."); 
					break;
                default: 
					System.out.println("Invalid choice!!Try again.");
            }
        } while (choice != 5);
    }
	
    static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
		 
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
		
        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();
        scanner.nextLine();

        students.add(new Student(id,name,marks));
        System.out.println("\nStudent added successfully!");
    }

    static void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("\nNo students found.");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        String id = scanner.nextLine();
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                System.out.println("\nStudent Found: \n"+ s);
                return;
            }
        }
        System.out.println("\nStudent with ID "+ id +" not found.");
    }

    static void calculateAverage() {
        if (students.isEmpty()) {
            System.out.println("\nNo students to calculate average.");
            return;
        }
        double total = 0;
        for (Student s : students) {
            total += s.getMarks();
        }
        System.out.println("\nAverage Marks: %.2f%n" + total/students.size());
    }
}