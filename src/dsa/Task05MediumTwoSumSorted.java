package dsa;

import java.util.Scanner;

public class Task05MediumTwoSumSorted {
    public static void main(String[] args) {
        int[] arr = {12, 22, 23, 32, 33, 34, 43, 56, 77, 87, 90, 98};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to be searched: ");
        int target = sc.nextInt();
        int[] found = findPair(arr,target);
        if (found[0]==-1){
            System.out.println("No pair found");
        }
        else{
            System.out.println("Pair found");

            System.out.printf("Pairs are %d and %d indexes are %d and %d",arr[found[0]],arr[found[1]],found[0],found[1]);
        }





    }

    public static int[] findPair(int[] arr, int target){

        int start = 0;
        int end = arr.length - 1;
        int[] pairs = {start,end};
        while(start < end){
            int sum = arr[start] + arr[end];
            if(sum == target){
                pairs[0] = start;
                pairs[1] = end;
                return pairs;
            }
            else if(sum < target){
                start++;
            }
            else if(sum > target){
                end--;
            }

        }
        start = -1;
        end = -1;
        pairs[0] = start;
        pairs[1] = end;
        return pairs ;


    }

}
