
    import java.util.*;

class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String A = sc.nextLine();

        String reversed = "";
        for (int i = A.length() - 1; i >= 0; i--) {
            reversed += A.charAt(i);
        }

        if (A.equals(reversed)) {
            System.out.println("The given string is a palindrome");
        } else {
            System.out.println("It is not a palindrome");
        }

        sc.close();
    }
}
