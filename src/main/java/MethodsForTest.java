public class MethodsForTest {

    public static boolean isPalindrome(String s) {
        s = s.replace(" ", "");
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        String rev = sb.toString();
        return s.equalsIgnoreCase(rev);
    }

    public static String insertFrom(String s, int index, String ins) {
        StringBuilder sb = new StringBuilder(s);
        sb.insert(index, ins);
        return sb.toString();
    }
}