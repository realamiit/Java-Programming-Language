public class printTheLargeIn3num {
    public static void main(String[] args) {
        int A = 9;
        int B = 11;
        int C = 1;
        
        if((A > B) && (B < A)){
            System.out.println("Largest is A");
        }else if(B >= C){
            System.out.println("Largest is B");
        } else {
            System.out.println("Largest is C");
        }
    }
}
