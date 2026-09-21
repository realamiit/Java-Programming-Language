import java.util.Scanner;

/**
 * Array in Input, Output & Update
 */
public class ArrayIOU {
    
    public static void main(String[] args) {
        int marks[] = new int[100];

        Scanner sc = new Scanner(System.in);
        // This is the easy way to take input from user 
        // int pyh;
        // int phy =  sc.nextInt();
        
        System.out.println("Enter Your Physics Marks :");
        marks[0] = sc.nextInt(); // Physics
        System.out.println("Enter Your Chemetry Marks :");
        marks[1] = sc.nextInt(); // Chemestry
        System.out.println("Enter Your Mathmatics Marks :");
        marks[2] = sc.nextInt(); // Mathmatics
        System.out.println("Enter Your Computer Network Marks :");
        marks[3] = sc.nextInt(); // Computer Network
        System.out.println("Enter Your Java Marks :");
        marks[4] = sc.nextInt(); // java 
        System.out.println("Enter Your Verbal Communication Marks :");
        marks[5] = sc.nextInt(); // Verbal Communication
        System.out.println("Enter Your Software Engineering  Marks :");
        marks[6] = sc.nextInt(); // Software Engineering(SDLC)
        System.out.println("Enter Your Data Structure & Algorithem Marks");
        marks[7] = sc.nextInt(); // Data Structure & Algorithem

        System.out.println("Computer network : "+marks[0]);
        System.out.println("Computer Arcetecture : "+marks[1]);
        System.out.println("Data Structure & Algorithem : "+marks[2]);
        System.out.println("Computer Software : "+marks[3]);
        System.out.println("Computer Programming : "+marks[4]);
        System.out.println("SLC : "+marks[5]);
        System.out.println("Java : "+marks[6]);
        System.out.println("MERN Stack : "+marks[7]);

        marks[2] = marks[2] + 1;  // Any Operaters we can use here as per need
        System.out.println("Data Structure & Algorithem = "+marks[2]);

        // Find Precentage of the all subject

        int Precentage = (marks[0] + marks[1] + marks[2] + marks[3] + marks[4] + marks[5] + marks[6] + marks[7]) / 8;
        System.out.println("Precentage of all Subject : " +Precentage+"%");

        System.out.println("Array ki Lenth Hain : "+marks.length);

        sc.close();
    }
}