package Recursion;

import java.util.Arrays;

public class RecursionBasics {
    public static void main(String[] args) {
//        print1toN(5);
//        System.out.println( "getSumOfNaturalNumber(5) : "+getSumOfNaturalNumber(10));
//        System.out.println( "getSumOfNaturalNumber(5) : "+getSumOfNaturalNumberTail(10, 0));
//        System.out.println( "sumOfDigits(253) : "+sumOfDigits(253));

//        int [] rev = reverseArray(new int[]{1,2,3,4,5,6,7,8,9,10});
//        Arrays.stream(rev).forEach(System.out::println);

                System.out.println( "power(2,3)) : "+power(2,3));

    }
    public static void print1toN(int n){
        if(n == 0)
            return;
        print1toN(n-1);
        System.out.println(n);
    }

    public static int getSumOfNaturalNumber(int n){

         if(n == 0 ) return 0;
        return n+ getSumOfNaturalNumber(n-1);
    }

    public static int getSumOfNaturalNumberTail(int n , int acc){

        if(n == 0 ) return acc;
        return getSumOfNaturalNumberTail(n-1 , n+acc);
    }

    public  static  int sumOfDigits(int n){
        if(n == 0) return 0;
        int d = n % 10;
        return d + sumOfDigits(n/10);
    }


    public  static  int[] reverseArray(int[] arr){
        int low = 0;
        int high = arr.length-1;
        while(low<high){
            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low++;
            high--;
        }
        return  arr;
    }

    /**
     * Find power of a number (xⁿ)
     */
    public static int  power(int x , int n){
        if(n == 0) return 1;
        return x * power(x , n-1);
    }

    /**
     * Count digits in a number
     */
//    public static  int countDigits(int n){
//
//        n = n % 10;
//    }





//    public static void print1toN(int n){
//        if(n == 0)
//            return;
//        System.out.println(n);
//        print1toN(n-1);
//    }


//    public static int maxSubArray(int[] arr) {
//        int currentMax = arr[0];
//        int globalMax = arr[0];
//
//        for (int i = 1; i < arr.length; i++) {
//            currentMax = Math.max(arr[i], currentMax + arr[i]);
//            globalMax = Math.max(globalMax, currentMax);
//        }
//
//        return globalMax;
//    }
//
//    public static void main(String[] args) {
//        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
//        System.out.println("Maximum Subarray Sum: " + maxSubArray(arr));
//    }
}
