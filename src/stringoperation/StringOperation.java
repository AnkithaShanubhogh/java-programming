package stringoperation;

public class StringOperation {

    public int getLength(String str) {
        return str.length();
    }

    public String toUpperCase(String str) {
        return str.toUpperCase();
    }

    public String toLowerCase(String str) {
        return str.toLowerCase();
    }

    public String reverseString(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    public boolean isPalindrome(String str) {
        return str.equalsIgnoreCase(reverseString(str));
    }

    public static void main(String[] args) {

        StringOperation ops = new StringOperation();

        String str = "Madam";

        System.out.println("Original String: " + str);
        System.out.println("Length: " + ops.getLength(str));
        System.out.println("Uppercase: " + ops.toUpperCase(str));
        System.out.println("Lowercase: " + ops.toLowerCase(str));
        System.out.println("Reverse: " + ops.reverseString(str));
        System.out.println("Palindrome: " + ops.isPalindrome(str));
    }
}