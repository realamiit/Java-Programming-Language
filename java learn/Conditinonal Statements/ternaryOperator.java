public class ternaryOperator {
    public static void main(String[] args) {
        int num = 26;
        
        String result = ((num % 2 ) ==0 )? "even" : "odd";

        System.out.println(result);
    }
}

/*
    Trenary Operator
 > The ternary Operator in java is a concise, one-line shortcut for the traditional if-else Statement . 
   It is the only operator in java that takes three operands: a boolean consation, 
   a value if the condation is true , and value if condation is false.
   STRUCTURE IS this
   Variable = Condation ? Value_if_true : Valur_if_false;

 variable = Condation? Statement1 : Statement2;
 
 Example- 
  
 Boolean Larger = (5>3) ? 5 : 3;

 Strint = ((5>3) == 0) ?"Even" : "Odd";

*/
