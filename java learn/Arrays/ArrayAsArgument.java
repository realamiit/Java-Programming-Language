public class ArrayAsArgument {
    public static void Update(int marks[50], int nonChangable) {
        nonChangable = 10;
        for (int i = 0; i < marks.length; i++) { // call by Referance
            marks[i] = marks[i] + 1;
        }
    }

    public static void main(String[] args) {
        int marks[] = { 98, 99, 89, 79, 88 };
        int nonChangable = 20;
        Update(marks, nonChangable); // call to update our marks
        System.out.println(nonChangable); // is array ki value change nhi huyiii 
        // kyuki aise situvation me Arrays by referance pass hoge
        // To print our updated marks of Student
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println();
    }
}

/**
 * Passing Array as Argument
 * Note: Arrays Pass by Referance
 yha pe Array ko as a argument Call kiya ja rha hai kaise ki
 hmare Array ki joo bhi Stituvation hai ussko call bhi krna hai to hme as a argument apne 
 marks me +1 add krke btana jaise ko input me 98,99,89,79 than the output
 is : 99,100,90,80 ye uska aoutput aur jo hmne eek aur 
 nonchangable bnaya hai uski value nhi change hogiiii kyuki vo hmare array ke bahr hai 
 hm kuch changes krte hai aur hme 
 */
