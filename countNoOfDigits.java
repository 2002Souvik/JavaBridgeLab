public class countNoOfDigits {
    public static void main(String[] args) {
        int n = 21689;
        countDigits(n);
    }

    public static void countDigits(int n) {
        int count = 0;
        while (n > 0) {
            count++; // Increment count for each digit
            n /= 10; // Remove the last digit
        }
        System.out.println("Number of digits: " + count);
    }
}
