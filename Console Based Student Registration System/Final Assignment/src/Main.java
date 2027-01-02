import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.HashMap;

public class Main {

   static HashMap<String, String> Students = new HashMap<String, String>();

    public static void main(String[] args) {

        String role = "Administrator";

        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n====== Student Control Panel ======");
            System.out.println("Welcome back, " + role);
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student in Course");
            System.out.println("4. Drop Student from Course");
            System.out.println("5. View Student Details");
            System.out.println("6. Exit");
            System.out.println("Enter your choice: ");

            try{
                choice = scanner.nextInt();
                scanner.nextLine();
            }
            catch(InputMismatchException e)
            {
                System.out.println("Error: Please enter a number from 1 to 6.");
                scanner.nextLine();
                choice = 0;
                continue;
            }

            switch(choice){
                case 1:
                    //Initialize variables
                    String studentId;
                    String studentName;

                    System.out.println("Enter the student's id: ");
                    studentId = scanner.nextLine();

                    System.out.println("Enter the student's name: ");
                    studentName = scanner.nextLine();

                    Students.put(studentId,studentName);
                    break;
                case 5:
                    System.out.println(Students);
                    break;
                default:
                    System.out.println("Error: Please enter a number from 1 to 6.");
                    break;

            }

        } while (choice != 6);

        //Exit sequence
        System.out.println("Programme will exit.");
        scanner.close();

    }
}