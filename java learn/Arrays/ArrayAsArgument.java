/**
 * Passing Array as Argument
 */
public class ArrayAsArgument {
    public static void Update(int marks[]) {
        for(int i=0; i<marks.length; i++) {  // call by Referance
            marks[i] = marks[i] + 1;
        }
    }

    public static void main(String[] args) {
        int marks[] = {98, 99, 89, 79};
        Update(marks);          // call to update our marks

        // To print our updated marks of Student
        for(int i=0; i<marks.length; i++) {
            System.out.print(marks[i]+" ");
        }
        System.out.println();
    }
}