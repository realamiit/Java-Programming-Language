public class insertionSort{
    public static void insertion_Sort(int arr[]) {
        for(int i=1; i<arr.length; i++) {
            int curr = arr[i];
            int prev = i-1;

            // finding out the correct position to insert
            while(prev >= 0 && arr[prev] > curr) {   // agr ulta kre to ye Decending order me output dega 
                arr[prev+1] = arr[prev];
                prev--;
            }
            // insertion
            arr[prev+1] = curr;
        }
    }
    
    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 7, 1, 5, 3};
        insertion_Sort(arr);
        printArr(arr);
    }
}

// in line 27  occuring error (why it occuring error in this pirtuicular the error is illagle start error)