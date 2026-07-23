import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Radius of Area of circle");
    //     double radius = sc.nextDouble();
    //    double area = Math.PI * radius * radius;  // Math.PI  == 3.14159 (22/7) 22 upon 7
    //    System.out.println("The Are of circle is : " + area);

       float rad = sc.nextFloat();
       double AreaOfCircle = 3.14 * rad *  rad;  // Math.PI  == 3.14159 also we can use 3.14, (22/7) 22 upon 7
       System.out.println("The Are of circle is : " + AreaOfCircle);
       sc.close();
    }
}
