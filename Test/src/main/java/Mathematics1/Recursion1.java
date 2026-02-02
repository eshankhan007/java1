package Mathematics1;

import java.util.Arrays;

public class Recursion1 {
    public static void main(String[] args) {
//        printName(5);
//        printNto1(4);
//        printNto1UsingTwoParam(3,1);
//        print1toN(1, 5);

//        print1toNBackTracking(3,3);
//        int sumOf1ToN = getSumOfFirstNNumber(5);
//        System.out.println(sumOf1ToN);

        System.out.println(factorial(5));


//        printArrayReverse(new int[]{10, 9, 7, 5, 3, 1}, 6);

//        int[] arr = {10, 9, 7, 5, 3, 1};
//        reverseArrayUsingRecursion(arr, 0, arr.length - 1);
//        Arrays.stream(arr).forEach(x -> System.out.print(x + " , "));

//        System.out.println(palindromeRecursive("abcd" , 0));
//        System.out.println(palindromeRecursive("12321" , 0));

//        fibonacciIterative(5);
//        System.out.println();
//        fibonacciIterative(15);

//        printfibonacciRecursiveList(5);

//        System.out.println(power(2, 3));
//        System.out.println(power(2, 5));
//        System.out.println(power(3, 3));
//        System.out.println(power(5, 3));

//        countDown(5);

//        System.out.println(reverseNumber(1234));
//        System.out.println(reverseNumberRecursive(12345, 0));

//        System.out.println(convertDecimalToBinary(10));
//        System.out.println(convertDecimalToBinary(8));

//        System.out.println(convertDecimalToBinaryRecursive(5, ""));
//        System.out.println(convertDecimalToBinaryRecursive(10, ""));
//        System.out.println(convertDecimalToBinaryRecursive(8, ""));
//        System.out.println(convertDecimalToBinaryRecursive(0, ""));
//        System.out.println(convertDecimalToBinaryRecursive(1, ""));

//        System.out.println(sumOfDigits(12345));

//        System.out.println(sumOfDigitsRecursive(12345, 0));
//        System.out.println(sumOfDigitsRecursive(1000011111, 0));

//        System.out.println("-1 : "+ myAtoi("-1"));
//        System.out.println("1 : "+ myAtoi("1"));
//        System.out.println("0 : "+ myAtoi("0"));
//        System.out.println("123 : "+ myAtoi("123"));

    }


    public static void printName(int n) {

        if (n == 0) return;
        System.out.println("Eshan: " + n);

        printName(n - 1);

    }


    public static void printNto1(int n) {

        if (n == 0) return;
        System.out.println(n);
        printNto1(n - 1);
    }

    public static void printNto1UsingTwoParam(int i, int n) {
        if (i < n) return;

        System.out.println(i);
        printNto1UsingTwoParam(i - 1, n);
    }

    public static void print1toN(int i, int n) {

        if (i > n) return;

        System.out.println(i);
        print1toN(i+1, n);
    }

    // you are not allowed to use +1 as above and call the function with max value of n
    public static void print1toNBackTracking(int i, int n) {

        if (i < 1) return;

        print1toNBackTracking(i-1, n);
        System.out.println(i);
    }

    public static int getSumOfFirstNNumber(int n) {
        if (n == 0) return 0;
        return n + getSumOfFirstNNumber(n - 1);
    }

    public static int factorial(int n) {

        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    // printing the array in reverse order
    public static void printArrayReverse(int arr[], int length) {

        if (length == 0) return;

        System.out.println(arr[length - 1]);

        printArrayReverse(arr, --length);
    }

    // instead of printing the array in reverse order we should retrun the reverse array in memory.
    public static void reverseArrayUsingRecursion(int arr[], int start, int end) {
        if (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            end--;
            reverseArrayUsingRecursion(arr, start, end);
        }
    }

    //palindrome
    public static boolean palindromeRecursive(String str, int i) {

        if (i >= str.length() / 2) return true;

        if (str.charAt(i) != str.charAt(str.length() - i - 1)) return false;

        return palindromeRecursive(str, i + 1);

    }

    //    Input: N = 5
//    Output: 0 1 1 2 3 5
    public static void fibonacciIterative(int n) {
        int fib[] = new int[n];
        fib[0] = 0;
        fib[1] = 1;

        for (int i = 2; i < n; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }

        Arrays.stream(fib).forEach(x -> System.out.print(x + " "));
    }

    public static void printfibonacciRecursiveList(int n) {
        System.out.println("Fibonacci series of  numbers are :" + n);
        for (int i = 0; i <= n; i++) {
            System.out.print(fibonacciRecursive(i) + " , ");
        }
    }

    public static int fibonacciRecursive(int n) {

        if (n == 0 || n == 1) {
            return n;
        }

        int last = fibonacciRecursive(n - 1);
        int secondLast = fibonacciRecursive(n - 2);

        return secondLast + last;
    }


    public static int power(int x, int n) {

        if (n == 0) return 1;

        return x * power(x, n - 1);

    }

    public static void countDown(int number){

        if (number == 0) return;
        System.out.print(number+" ,");

        countDown(number-1);

    }

    public static int reverseNumber(int num){
        int rev = 0;
        while (num != 0){
            int digit = num %10;
            num /= 10;
            rev = rev*10+ digit;
        }
        return rev;
    }

    public static int reverseNumberRecursive(int num, int rev){
        //12345
        if (num == 0){
            return rev;
        }
        int digit = num %10;
        rev = rev*10+ digit;
        return reverseNumberRecursive (num / 10, rev);
    }


    public static String convertDecimalToBinary(int num){
        String binary =  "";
        while(num != 0){
//            if (num%2 == 0){
//                binary = binary + 0;
//            }else{
//                binary = binary + 1;
//            }

            int remainder = num % 2;
            binary = remainder + binary;
            num = num/2;
        }
        return binary;
//        return new StringBuilder(binary).reverse().toString();
    }

    public static String convertDecimalToBinaryRecursive(int num, String binary) {

        if (num == 0) {
            return binary;
        }
        int remainder = num % 2;
        return convertDecimalToBinaryRecursive(num / 2, remainder + binary);
//        return new StringBuilder(binary).reverse().toString();
    }


    public static int sumOfDigits(int num) {
        int sum = 0;
        while (num != 0) {
            int digit = num % 10;
            sum = sum + digit;
            num = num / 10;
        }
        return sum;
    }

    public static int sumOfDigitsRecursive(int num, int sum) {
        if(num == 0) {
            return sum;
        }
            int digit = num % 10;
         return sumOfDigitsRecursive(  num / 10, sum + digit);

    }

    public static int myAtoi(String str){ //123
        str = str.trim();
        if (str.length() == 0) return 0;

        Character minus = 'a';
        int num = 0;
        if( str.charAt(0) == '-') {
            minus = str.charAt(0);
        }
        int i = 0;
        while (str.length() != i){
           if (minus == '-'){
               i = 1;
           }
            int digit =  str.charAt(i) - '0';
            i++;
            num = num * 10 + digit;
       }
        if (minus == '-'){
            return -num;
        }
        return num;

    }

}