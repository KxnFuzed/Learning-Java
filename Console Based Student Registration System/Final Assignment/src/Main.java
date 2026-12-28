import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Scanner initialised/injected
        Scanner scanner = new Scanner(System.in);

        int choice;

        String role = "Administrator";

        //Student details
        int studentId;
        String studentName;

        //Course details
        int courseId;
        String courseName;
        int maxCapacity;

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
            choice = scanner.nextInt(); //Might need to remove for subforms.

            switch(choice){
                case 1:
            }

        }while (choice != 6);

        System.out.println("Programme will exit.");
        scanner.close();

    }
}