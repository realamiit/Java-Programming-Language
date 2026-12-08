public class validAnagram {

    public static void ValidAnagram(int s, int t) {
        if(s.length != t.length) {
            return false;
        }
        char[] sSort = s.toCharArray();
        char[] tSort = t.toCharArray();
        Arrays.sort(sSort);
        Arrays.sort(tSort);
    }
    public static void main(String[] args) {
        int s = "Str";
        int t = "Star";
    }
}