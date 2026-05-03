public class LargestElement {

    public static void main(String[] args) {

        int[] arr = {2, 5, 1, 3, 0};

        int max = arr[0]; // assume first is largest

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Largest element is: " + max);
    }
}