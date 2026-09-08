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
        
    
        marks[0] = sc.nextInt(); // Physics
        marks[1] = sc.nextInt(); // Chemastry
        marks[2] = sc.nextInt(); // Mathmatics
        marks[3] = sc.nextInt(); // Computer Network
        marks[4] = sc.nextInt(); // java 
        marks[5] = sc.nextInt(); // Busseness Communication
        marks[6] = sc.nextInt(); // Software Engineering(SDLC)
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