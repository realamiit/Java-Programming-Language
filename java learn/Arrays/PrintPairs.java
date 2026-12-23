/**
 * Print Pairs of Array
 */
public class PrintPairs {

    public static void Pairs(int arr[]) { 
        int tp = 0;
        for(int i=0; i<arr.length; i++) {
            int current = arr[i];     //  this is Are Array Current Location
            for(int j = i+1; j<arr.length; j++) {
                System.out.print("("+current+","+arr[j]+")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("Total Pairs = "+ tp);
    }

    public static void main(String[] args) {
        int arr[] = {2, 4 ,5, 6, 12, 14};
        Pairs(arr);
        }
}
// here is output :
/*
(2,4)(2,5)(2,6)(2,12)(2,14)
(4,5)(4,6)(4,12)(4,14)
(5,6)(5,12)(5,14)
(6,12)(6,14)
(12,14)

Total numbers of pairs = 15

Time Complexicity : O(N2)
Space Complexicity : O(1)

tp proportional to n2 thatts why n+(n-1)+(n-2)+(n-3)+(n-4)+(n-5) so on thats whyy */