public class LogicalOperator {
    public static void main(String[] args) {
        System.out.println((4>3) && (5>2));  
        System.out.println((3>5) || (5<0));
        System.out.println(!(5>7));
    }
}


/*
&& (Logical AND)  only (true && true  =  true) baki sare false hoge 

|| (Logical OR)  in this situation only false || false = false baki sare true hoge

! (logical NOT)  if any condation is true than it makes false and if false it return true
*/
