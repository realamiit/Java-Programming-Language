import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String s1 = sc.next();
        System.out.println("Enter your age");
        int s2 = sc.nextInt();
        // System.out.println("Enter your Father Name");
        // String s3 = sc.nextLine();   // Also we can use next/nextLine 
        System.out.println("Enter your CGPA Which you Achive In Your whole Graduation");
        float f1 = sc.nextFloat(); 
        System.out.println("Ener youe byte value");
        byte b1 = sc.nextByte();  //  and also keeep in your mind  byte has there own limit which is [-128 to 127] all no of byte is 256 we can't byond the limit of  like 257,399,-154 or any number 
        System.out.println("Make Sure Are you Indian true/false");
        boolean  B2 = sc.nextBoolean(); 
        System.out.println("Enter Short type Value ");
        short shortt = sc.nextShort();  // it have there limit of range -32,768 to 32,767 memory size is 2 bytes(16bits) default value is zero(0)
        System.out.println("Enter your Long type value "); 
        long longg = sc.nextLong(); // also it have there own limit from  -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807 memory size is 8bytes(64bits)

        System.out.println(s1+s2+f1+b1+B2+shortt+longg);



        sc.close();
    }
    
}


/*  Userinput in java 
next
nextLine
nextInt
nextByte
nextFloat
nextDouble
nextBoolean
nextShort
nextLong
*/