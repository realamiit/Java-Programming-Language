public class DataTypes {
    public static void main(String[] args) {
        // premitive Datatypes

        byte b = 8; // Byte jo hii ye memory ke undr 1byte leta hai [ye -128 to 127] means
                    //  total 256 numbers hote hai jinhe hm byte beriable ke undr store krwa skten hian if we want to store 128, 299,129 it gave us error
        System.out.println(b);
        char a  = 'f';  // 2 Bytes takes space in memory
        System.out.println(a);
        boolean var =  true;  // 2 Bytes takes space in memory
        System.out.println(var); 
        float price = 12;   // 1 Bytes takes space in memory
        System.out.println(price);
        int number = 10;   //  4 Bytes takes space in memory
        System.out.println(number);
        // long  // 8 Bytes takes space in memory
        // double  // 4 Bytes takes space in memory
        short s = 240; // 8 Bytes takes space in memory
        System.out.println(s);
    }
    
}
