/** 
 * Print Subarrays
 */
public class PrintSubarrays {
    public static void Print_subarrays(int Number[]) {
        int ts = 0;
        int n = Number.length;
        int SumOfSubArr = n * (n+1) /2;
        for (int i = 0; i < Number.length; i++) {
            int Start = i;
            for (int j = i; j < Number.length; j++) {
                int End = j;
                int sum = 0;
                String subarrayText = "";
                for (int k = Start; k <= End; k++) {
                    System.out.print(Number[k] + " ");
                    sum += Number[k];
                }
                ts++;
                System.out.println(subarrayText + " : Subarray of Sum : " +sum);
                System.out.println();

    
            }
            System.out.println();
        }
        System.out.println(SumOfSubArr);
        System.out.println("Totam SubArray is : "+ts);
    }

    public static void main(String[] args) {
        int[] Number = { 2, 4, 5, 7, 8 ,9, 10, 11, 22};

        Print_subarrays(Number);
    }
}


//   Ai By Inhenced the Same code  and isne mere third loop ko hi hta diya 

// public class PrintSubarrays {
//     public static void Print_subarrays(int Number[]) {
//         int ts = 0;
//         int n = Number.length;
//         int SumOfSubArr = n * (n + 1) / 2;

//         for (int i = 0; i < Number.length; i++) {
//             int sum = 0; 
//             String subarrayText = ""; // Printing ko track karne ke liye

//             for (int j = i; j < Number.length; j++) {
//                 sum += Number[j]; // 💡 Purane sum me bas agla element add kar diya (No 3rd loop!)
                
//                 subarrayText += Number[j] + " "; 
//                 System.out.println(subarrayText + " : Subarray of Sum : " + sum);
//                 ts++;
//             }
//             System.out.println();
//         }
//         System.out.println("Expected Total: " + SumOfSubArr);
//         System.out.println("Total SubArray counted is : " + ts);
//     }

//     public static void main(String[] args) {
//         int[] Number = { 2, 4, 5, 7, 8, 9, 10 };
//         Print_subarrays(Number);
//     }
// }
