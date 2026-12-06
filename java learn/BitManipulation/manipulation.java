public class manipulation {
    public static int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
        // XOR cancel out duplicate numberss
            result ^= num; 
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {4, 1, 2, 1, 2};
        System.out.println("Unique element: " + singleNumber(nums)); 
        
    }
}

// 1. Humne ek variable banaya result!! jiski initial value 0 hai
// 2. Array ke har element ko ek ek ek karke num variable mein store karaya
// 3. Iska actual meaning haii 
// 4. Matlab current result aur current array element ka XOR perform karooo
// 5. Finally jo answer milega, use return kar doo
