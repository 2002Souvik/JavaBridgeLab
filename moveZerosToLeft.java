public class moveZerosToLeft {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        moveZeros(arr);
    }

    public static void moveZeros(int[] arr) {
        int n = arr.length;
        int count = 0; // Count of non-zero elements

        // Traverse the array and move non-zero elements to the front
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[count++] = arr[i];
            }
        }

        // Fill remaining positions with zeros
        while (count < n) {
            arr[count++] = 0;
        }

        // Print the modified array
        System.out.print("Array after moving zeros to left: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
