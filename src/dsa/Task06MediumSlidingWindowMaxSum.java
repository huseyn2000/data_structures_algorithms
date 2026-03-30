package dsa;

public class Task06MediumSlidingWindowMaxSum {
    public static void main(String[] args) {
        int[] arr = {5, 2, -1, 0, 3, 11, 43};
        int k = 3;

        int[] result = maxSum(arr, k);

        if (result[0] == -1) {
            System.out.println("Invalid input");
        } else {
            int maxSum = result[0];
            int startIndex = result[1];

            System.out.println("MAX SUM = " + maxSum);

            System.out.print("Window = [");
            for (int i = startIndex; i < startIndex + k; i++) {
                System.out.print(arr[i]);
                if (i < startIndex + k - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }

    public static int[] maxSum(int[] arr, int k) {

        // validation
        if (k <= 0 || k > arr.length) {
            return new int[]{-1, -1};
        }

        // first window sum
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;
        int bestStartIndex = 0;

        // sliding window
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k];

            if (windowSum > maxSum) {
                maxSum = windowSum;
                bestStartIndex = i - k + 1;
            }
        }

        return new int[]{maxSum, bestStartIndex};
    }
}