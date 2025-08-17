public class salmanNumber {
    public static void main(String[] args) {
        int n = 25;
        isSalmanNumber(n);
    }

    public static void isSalmanNumber(int n) {
        int square = n * n;

        // Find 10^d where d = number of digits in n
        int temp = n;
        int pow = 1;
        while (temp > 0) {
            pow *= 10;
            temp /= 10;
        }

        if (square % pow == n) {
            System.out.println(n + " is a Salman number.");
        } else {
            System.out.println(n + " is not a Shahrukh number.");
        }
    }
}
