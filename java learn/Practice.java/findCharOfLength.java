public class findCharOfLength{

    public static void main(String[] args) {
        String[] words = {"apple", "banana", "pear", "pineapple", "grape"};
          String selectWord = "";

          for (int i = 0; i < words.length; i++) {

            if (words[i].length() > selectWord.length()) {
                selectWord = words[i];
            }
        }
            System.out.println(selectWord);
    }
}


//  Time Complexity : O(n)  because Array ki length baar baar cheak hog thrue the whilw loop
//  Space Complexity : O(1) because no neeed Use Extra Space