import java.util.Scanner;

public class KeypadProblem{

    public static String arr[] = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public static void inKeypad(String str, int idx, String combination) {
        if (idx == str.length()) {
            System.out.println(combination);
            return;
        }

        char currChar = str.charAt(idx);
        String mapping = arr[currChar - '0'];

        for (int i = 0; i < mapping.length(); i++) {
            inKeypad(str, idx + 1, combination + mapping.charAt(i));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter digits: ");
        String str = sc.nextLine();
        inKeypad(str, 0, "");
        sc.close();
    }
}
