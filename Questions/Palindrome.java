import java.util.Scanner;

public class Palindrome {

    public static boolean palindrome(String str) {


        int l=0;
        int r = str.length()-1;

        while (l<r) {
            if (str.charAt(l) != str.charAt(r)) {
                return false;

            }
            r--;
            l++;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(palindrome(s));
        sc.close();

    }
}
