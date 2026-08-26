/**
 * scope
 * method scope of a variables ka mtlb ye hota hai ki hm main functionke undr koyi variables bnate hai to hm define krne ke baad hi use access kr skte hai ya use kr skte  hain to kyuki compiller jo hai vo line by line compile krta hai code ko to pehele agr hm kotyi variables bnate hai tbhi usko use kr payege  
 */
public class scope {
    public static void methodScope(int a, int b){
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        methodScope(4,6);
    }
}