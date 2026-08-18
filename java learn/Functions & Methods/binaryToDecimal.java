/*
binary to decimal 
calculate using this code(function)
*/
public class binaryToDecimal {
    public static void BinaryToDecimal(int binNum) {
        int myNum = binNum;
        int decNum = 0;
        int pow =0;

        while (binNum > 0) {
            int lastDigit = binNum % 10;  // Extract the number from last
            decNum = decNum + lastDigit * (int)Math.pow(2, pow);

            pow++;
            binNum = binNum/10;
        }
        System.out.println("Decimal of "+ myNum+ " = "+ decNum);

    }
    public static void main(String[] args) {
        BinaryToDecimal(110111);
    }
}
