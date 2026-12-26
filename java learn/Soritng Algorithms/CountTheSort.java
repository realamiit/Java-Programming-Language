public class CountTheSort{

    public static void printArr(int arr[]) {
        double n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i < arr.length + 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void countingSort(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i<=arr.length; i++) {
            largest = Math.max(largest, arr[i]);

        }
        int count[] =  new int[largest+1]; // positive
        for(int i=0; i< arr.length; i++) {
            count[arr[i]]++;
        }

        //Sorting method
        int j = 0;
        for(int i=0; i<arr.length; i++) {
            while(count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {4, 5, 3, 2, 8};
        countingSort(arr);
        printArr(arr);
    }
}