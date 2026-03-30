package dsa;

public class Task04EasyDuplicateCounter {
    public static void main(String[] args) {
        int[] arr = {2, 5, 2, 10, 7, 5, 3, 10, 10, 1};

        int[] freq = new int[21];

        int duplicateCount = 0;

        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.printf("Value - %d and frequency %d %n", i, freq[i]);
            }

            if (freq[i] > 1) {
                duplicateCount++;
            }

        }

        System.out.printf("Duplicate count -  %d",duplicateCount);

    }
}
