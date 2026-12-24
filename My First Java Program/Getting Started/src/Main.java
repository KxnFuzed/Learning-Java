import java.util.Scanner;

//Course: Java Programming Essentials by Edureka

public class Main {
    public static void main(String[] args) {

        //Module 1 - Basic Intro to OOP and Java with Jetbrains IDE

        //Data Types - The two main data types are Primitives and References.
        //Primitives - Store data in fixed memory allocations for efficiency, and performance.

        int Age = 16;
        double Salary = 15000;
        char Grade = 'A';

        //Reference or Non-primitives = Store memory addresses of object attributes and the size allocation depends on the size of the object.

        int[] Score = {3, 5, 6};

        for (int i = 0; i < Score.length; i++)
        {
            System.out.println(Score[i]);
            if(i == Score.length - 1)
            {
                System.out.printf("Score count: %s ", Score.length);
                System.out.println("");
            }
        }

        if(Age >= 18)
        {
            System.out.println("You are elligible to vote.");
        }
        else
        {
            int delta = 18 - Age;
            System.out.printf("You are not elligible to vote. You need to wait for %s years.", delta);
            System.out.println("");
        }

        //Else if's and switch cases are exactly the same as C#
        //Loops, whiles, fors, and do-whiles are also the same

        //Handling user input
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your new age: ");
        int newAge = sc.nextInt();

        System.out.println("Your new age is: " + newAge);
    }
}

//Classes
/* Java Allows multiple classes in a single file, but only one of the classes can be public,
usually the initializing class. */