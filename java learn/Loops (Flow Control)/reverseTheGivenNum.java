public class reverseTheGivenNum {
    public static void main(String[] args) {
        int n = 898394;
        int rev = 0;

        while (n > 0){
            int lastDigit = ( n % 10 );   //  here we find the lastDigit
            rev = (rev*10)+lastDigit;   //  these Are Formula
            n = n/10;   // yha hmne Update kiya 
        }

        System.out.println( "Reversed number is: " +rev); 
    }
}
