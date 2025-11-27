import java.util.Scanner;

public class IsInteger {
    public boolean isInteger(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        IsInteger checker = new IsInteger();


        System.out.println(checker.isInteger("123"));
        System.out.println(checker.isInteger("hello"));
        System.out.println(checker.isInteger("12a3"));
        System.out.println(checker.isInteger(""));
//    Given a string, determine if it is an integer. For example the
//    string “123” is an integer, but the string “hello” is not.
//
//    It is an integer if allocate characters in the string are digits.
//
//    Return true if it is an integer, or false if it is not.
//


    }
}