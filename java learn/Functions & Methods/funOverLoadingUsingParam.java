/*
function overloading depends on 
parameaters not  depends on return types
*/
// Function to calculate two numbers
public class funOverLoadingUsingParam {
    public static int sum(int a, int b) {
        return a + b;
    }
    // Function to calculate sum of three numbers
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }
    public static void main(String[] args) {
        System.out.println(sum(5, 3));
        System.out.println(sum(2,3, 3));
    }
    
}
