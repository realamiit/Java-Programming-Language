public class elseIf {
    public static void main(String[] args) {
        int age = 55;

        if(age >= 18){
            System.out.println("Your are Adult: ready to vote and Drive");
        } else if (age >= 16){
            System.out.println("Your are not Adult: not ready to vote and Drive");
        }else if (age >= 14){
            System.out.println("your are teenAger");
        } else if (age >= 5){
            System.out.println("Ready to go for School");
        }else if (age >= 2){
            System.out.println("You are Baby U have to just enjoy your childness");
        }
    }
}