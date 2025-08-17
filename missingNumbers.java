public class missingNumbers {
    public static void main(String[] args) {
        int[] arr = {6, 10, 12, 18, 24, 60, 74};
        findMissingNumbers(arr);
    }

    public static void findMissingNumbers(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int current = arr[i];
            int next = arr[i + 1];

            for (int num = current + 1; num < next; num++) {
                System.out.print(num + " ");
            }
        }
    }
}
