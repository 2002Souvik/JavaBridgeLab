public class secondSmallestnumber {
    public static void main(String[] args) {
        int[] arr = {9, 4, 5, 6, 1, 8, 15, 7};
        System.out.println("The second smallest number is: " + findSecondSmallest(arr));
    }

    public static int findSecondSmallest(int[] arr) {
        if (arr.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements.");
        }

        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num < first) {
                second = first;
                first = num;
            } else if (num < second && num != first) {
                second = num;
            }
        }

        if (second == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("No second smallest number found.");
        }

        return second;
    }
}
