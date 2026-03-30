package dsa;

import java.util.Scanner;

public class Task02EasyLinearSearch {
    public static void main(String[] args) {

        int[] arr = {12,34,33,77,22,98,56,32,87,43,23,90};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of target: ");

        int target = sc.nextInt();

        int index = linearSearch(arr,target);

        if (index == -1) {
            System.out.println("Not found");
        }
        else {

            System.out.printf("Index is %d  Value is %d" ,index,arr[index]);
        }

        sc.close();


    }

    public static int linearSearch(int[] arr, int target) {

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;


    }


}
