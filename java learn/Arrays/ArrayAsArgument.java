/**
 * Passing Array as Argument
 * Note: Arrays Pass by Referance
 */
public class ArrayAsArgument {
    public static void Update(int marks[], int nonChangable) {
        nonChangable = 10;
        for (int i = 0; i < marks.length; i++) { // call by Referance
            marks[i] = marks[i] + 1;
        }
    }

    public static void main(String[] args) {
        int marks[] = { 98, 99, 89, 79 };
        int nonChangable = 20;
        Update(marks, nonChangable); // call to update our marks
        System.out.println(nonChangable); // is array ki value change nhi huyiii kyuki aise situvation me Arrays by
                                          // referance pass hoge

        // To print our updated marks of Student
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println();
    }
}