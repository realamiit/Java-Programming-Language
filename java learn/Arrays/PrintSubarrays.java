/**
 * PrintSubarrays
 */
public class PrintSubarrays {
    public static void Print_subarrays(int Number[]) {
        int ts = 0;
        for (int i = 0; i < Number.length; i++) {
            int Start = i;
            for (int j = 0; j < Number.length; j++) {
                int End = j;
                for (int k = Start; k <= End; k++) {
                    System.out.print(Number[k] + " ");
                }
                ts++;
                System.out.println();
    
            }
            System.out.println();
        }
        System.out.println("Totam SubArray is : "+ts);
    }

    public static void main(String[] args) {
        int[] Number = { 2, 4, 5, 7, 8 ,9, 10};

        Print_subarrays(Number);
    }
}