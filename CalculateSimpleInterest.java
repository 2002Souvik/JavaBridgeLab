public class CalculateSimpleInterest {
    public static void main(String[] args) {
        double principal = 1000.0; // Example principal amount
        double rate = 5.0; // Example interest rate
        double time = 3.0; // Example time in years
        
        double simpleInterest = (principal * rate * time) / 100;
        System.out.println("The simple interest for a principal of " + principal + ", rate of " + rate + "%, and time of " + time + " years is: " + simpleInterest);
    }
}
