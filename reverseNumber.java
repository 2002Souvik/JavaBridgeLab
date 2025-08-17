public class reverseNumber {
    public static void main(String[] args) {
        int n = 7862;
        reverseTheNumber(n);
    }

    public static void reverseTheNumber(int n) {
        int reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + n % 10; // Add last digit to reversed
            n /= 10; // Remove the last digit
        }
        System.out.println("Reversed number: " + reversed);
    }
}
