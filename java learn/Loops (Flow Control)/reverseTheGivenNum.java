public class reverseTheGivenNum {
    public static void main(String[] args) {
        int n = 898394;
        int rev = 0;

        while (n > 0){
            int lastDigit = ( n % 10 );   //  here we Extract the lastDigit
            rev = (rev*10)+lastDigit;   //  these Are Formula
            n = n/10;   // yha hmne Update kiya 
        }

        System.out.println( "Reversed number is: " +rev); 
    }
}

/*

1. (num%10) => By we Extract the Data from Last digit of the given number
2. (num/10) => By this we can Delete the last digit og the given number and isi ke thrue ( hm update bhi krte hai )

Formula is: rev = rev * 10 + last digit;

*/