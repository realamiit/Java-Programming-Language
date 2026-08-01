/**
 * continue Statement
 * is use for skip an iteration
 */
public class continueStatement {
    public static void main(String[] args) {
        for(int i=1; i<=6; i++){
            if(i == 3){
                continue;
            }
            System.out.println(i);
        }
        System.out.println("Three is Skip by me go whit 4");
    }
}