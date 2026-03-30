package dsa;

public class Task03EasyMinMaxAndAverage {
    public static void main(String[] args) {
        int[] arr = {12,34,33,77,22,98,56,32,87,43,23,90};

        System.out.printf("MIN - %d  MAX - %d  AVG - %.2f",minimum(arr),maximum(arr),average(arr));


    }




    public static int minimum(int[] arr) {
        int min = arr[0];

        for(int i = 0; i < arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }


    public static int maximum(int[] arr) {
        int max = arr[0];

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }



    public static double average(int[] arr) {
        double sum = 0;

        for(int i = 0; i < arr.length; i++){

            sum += arr[i];


        }
        return sum / arr.length;
    }



}
