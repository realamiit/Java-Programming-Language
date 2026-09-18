

public class maximum {
    public static void main(String[] args) {
        int[] arr = {2, 9, 7, 8, 13, 66};

        int MAX_VALUE = arr[0];
        for(int i =0; i<arr.length; i++) {
            if(arr[i] > MAX_VALUE) {
                MAX_VALUE = arr[i];
            }
        }
        System.out.println(MAX_VALUE);
    }
}
