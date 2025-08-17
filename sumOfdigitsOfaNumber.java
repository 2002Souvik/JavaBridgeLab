public class sumOfdigitsOfaNumber {
    public static void main(String[] args){
        int n = 7861;
        findAlldigitsSum(n);
    }

    public static void findAlldigitsSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10; //Add last digit to n
            n /= 10; // Remove the last digit
        }
        System.out.println("Sum of digits: " + sum);
    }
}
