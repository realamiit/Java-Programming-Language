public class funOverLoadingUsingDataTypes {
    // function to calculate intiger sum 
    public static int sum(int a, int b) {
        return a + b;
    }
    // function to calculate float sum
    public static float sum(float a, float b) {
        return a + b;
    }
    public static void main(String[] args) {
        System.out.println(sum(4, 2));
        System.out.println(sum(2.4f,3.5f));
        System.out.println(sum(2.5f, 10));
        System.out.println(sum(9, 4.6f));
    }
}
