public class basicSorting {

    
    public static void bubbleSort(int arr[]) {
        for(int turn=0; turn<arr.length-1; turn++) {
            for(int j=0; j<arr.length- turn - 1; j++) {
                if(arr[j] > arr[j+1]) {

                    // Swap there
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    // }

    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 9, 3, 2};
        bubbleSort(arr);
        printArr(arr);
    }
}

//  this is not optmize because in Shorting there is many Algo that we can go and find the 
//and optmize the sollution 

// time  Complexity is = O(n)2
// Space Complexity is = O(log n)