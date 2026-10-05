/**
 * Lonaly Integer
 */
public class LonalyInteger {
    public static void Lonaly (int arr[]) {

        for(int i=1; i< arr.length; i++) {
            int result = arr[i] ^ arr[i];

            System.out.println(result);
        }
    }

    public static void lonaly(int arr[]) {
       int result = arr[0];
       for(int i=0; i<arr.length; i++) {
        result = result ^ arr[i];
        System.out.println(result);
       }
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 3, 3, 2, 4};

        lonaly(arr);
    }
}