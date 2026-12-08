import java.util.Arrays;

public class validAnagram {

    public static boolean ValidAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] sSort = s.toCharArray();
        char[] tSort = t.toCharArray();
        Arrays.sort(sSort);
        Arrays.sort(tSort);
        return Arrays.equals(sSort, tSort);
    }
    public static void main(String[] args) {
        String s = "racecar";
        String t = "carrace";
        System.out.println(ValidAnagram(s, t));
    }
}