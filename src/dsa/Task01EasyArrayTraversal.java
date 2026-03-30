package dsa;

public class Task01EasyArrayTraversal {
    public static void main(String[] args) {
        int sum = 0;

        int[] arr = {12,34,33,77,22,98,56,32,87,43,23,90};
        System.out.println("Traditional for");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println("Enhanced for");

        for (int i: arr ) {
            sum = sum + i;
        System.out.printf("Value %d  -- Running sum  --- %d%n",i,sum);

    }

        System.out.println("Final SUM - "+sum);

        int countEven = 0;
        int countOdd = 0;

        for (int i: arr ) {
            if (i % 2 == 0) {
                countEven = countEven + 1;
            }
            else
                countOdd = countOdd + 1;

        }
        System.out.println("Number of even: " + countEven);
        System.out.println("Number of odd: " + countOdd);

    }
}
