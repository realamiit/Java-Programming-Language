public class maximum {

    public static void Max_value(int arr[], int MAX_VALUE) {
        for(int i=0; i<arr.length; i++) {
            if(arr[i] > MAX_VALUE ) {
                MAX_VALUE = arr[i];
            }
        }
        System.out.println("Maximum value is : " + MAX_VALUE);
    }
    public static void main(String[] args) {
        int[] arr = {2, 9, 7, 8, 13, 66};
        int MAX_VALUE = arr[0];

        Max_value(arr, MAX_VALUE);
    }
}
