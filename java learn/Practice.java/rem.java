public class rem {
    public static void main(String[] args) {
        int n = 12345;
        int count = 0;
        int sum = 0;
        int temp = n;

        // Find sum of number of digits
        while (temp > 0) {
            sum += temp % 10;
            count++;
            temp /= 10;
        }
        double average = (double) sum / count;

        // Count digits greater than averageeee
        temp = n;
        int ans = 0;
        while (temp > 0) {
            int digit = temp % 10;
            if (digit > average) {
                ans++;
                temp /= 10;
            }
            while(n>10) {
                int digitSum = 0;
                while(n>0){
                    digitSum += n%10;
                    n= n/10;
                }
                n=digitSum;
            }
            
        }
        System.out.println(ans);
    }
}
