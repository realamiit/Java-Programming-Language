public class minimum {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 8, 1, 9, 6 };
         int min = arr[0];
        for (int i = 1; i <arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
             
        }
System.out.println(" Maximum number is " + min);
        
    }
}
