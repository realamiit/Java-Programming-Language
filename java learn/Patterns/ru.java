public class ru {
    public static void main(String[] args) {
        int[] arr = {22,33,54,55,97,13,28,93,59,69,21,40,82 };
        int[] array = {20};
        
          int muu= arr.hashCode();
          arr =   arr.clone();
          int arra = array.hashCode();
           System.out.println(arr);
                System.out.println(arr[5]);
                System.out.println(muu);
                System.out.println(arra);

         
         
    }
    
}
