public class HCFofNumbers {
    public static void main(String[] args) {
        int a = 12, b = 15;
        System.out.println("HCF of " + a + " and " + b + " is: " + hcf(a, b));
    }

    public static int hcf(int a, int b) {
        return gcd(a, b);
    }

    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
