public class ru {
    public static void main(String[] args) {
        int[] arr = {22,33,54,55,97,13,28,93,59,69,21,40,82};
        
          int muu= arr.hashCode();
          arr =   arr.clone();
           System.out.println(arr);
                System.out.println(arr[5]);
                System.out.println(muu);

         
         
    }
    
}
