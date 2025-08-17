import java.util.Scanner;

public class arijitNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();

        boolean isArijit = false;

        // Loop to find factor pairs
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                int j = n / i;
                if (Math.abs(i - j) == 1) {
                    isArijit = true;
                    break;
                }
            }
        }

        if (isArijit) {
            System.out.println(n + " is an Arijit Number");
        } else {
            System.out.println(n + " is NOT an Arijit Number");
        }
    }
}
