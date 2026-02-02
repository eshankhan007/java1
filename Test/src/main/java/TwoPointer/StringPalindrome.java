package TwoPointer;

import java.util.*;

public class StringPalindrome {

    public static void main(String[] args) {

//        System.out.println(  "checkPalindromeString(\"abcdcba\") : " +checkPalindromeString("abcdcba"));
//        System.out.println(  "checkPalindromeString(\"abcdcbaaaa\") : " +checkPalindromeString("abcdcbaaaa"));

//        System.out.println(  "checkPalindromeStringUsingTwoPointer(\"abcdcba\") : " +checkPalindromeStringUsingTwoPointer("abcdcba"));
//        System.out.println(  "checkPalindromeStringUsingTwoPointer(\"abcdcbaaaa\") : " +checkPalindromeStringUsingTwoPointer("abcdcbaaaa"));

//        System.out.println("reverseString(\"abcdef\"): " +reverseString("abcdef"));

//        int arr1[] = new int[]{1,2,10};
//        int arr2[] = new int[]{4,6,12};

//        mergeTwoSortedArray(arr1, arr2);

//        int res[] = twoSum1(new int[]{1,5,9,3} ,12);
//        System.out.println(Arrays.toString(res));

//        int res[] = twoSumUsingHashMap(new int[]{1,5,9,3} ,12);
//        System.out.println(Arrays.toString(res));


//        int res1[] = twoSumUsingTwoPointer(new int[]{1,5,9,3} ,12);
        int res1[] = twoSumUsingTwoPointer(new int[]{7,1,5,11} ,12);
        System.out.println("twoSumUsingTwoPointer : "+Arrays.toString(res1));


//        int[] ints = removeDuplicate(new int[]{1, 1, 1, 2, 2, 3, 4, 4, 4});
//        Arrays.stream(ints).forEach(System.out::println);

//        int[] ints1 = removeDuplicateUsingTwoPointer(new int[]{1, 1, 1, 2, 2, 3, 4, 4, 4});
//        Arrays.stream(ints1).forEach(System.out::println);


//        int[] ints2  = moveZerosToEndNaive(new int[]{1, 0, 0, 2, 0, 0, 4, 4, 4});
//        System.out.println(Arrays.toString(ints2));

//        int[] ints3 = {1, 0, 0, 2, 0, 0, 4, 4, 4};
//        moveZerosToEndTwoPointerWithSwap(ints3);
//        System.out.println(Arrays.toString(ints3));


//        int[] ints4 = {1, 0, 0, 2, 0, 0, 4, 4, 4};
//        moveZerosToEndTwoPointer2(ints4);
//        System.out.println(Arrays.toString(ints4));


//        System.out.println("validPalindrome2Naive(\"abcba\"): "+validPalindrome2Naive("abcba"));
//        System.out.println("validPalindrome2Naive(\"abca\"): "+validPalindrome2Naive("abca"));
//        System.out.println("validPalindrome2Naive(\"aaaavvv\"): "+validPalindrome2Naive("aaaavvv"));


//        System.out.println(":validPalindrome2Using2Pointer(\"abcba\") "+ validPalindrome2Using2Pointer("abcba"));
        System.out.println(":validPalindrome2Using2Pointer(\"abca\") :"+ validPalindrome2Using2Pointer("rotatxor"));
//        System.out.println(":validPalindrome2Using2Pointer(\"aaaavvv\") "+ validPalindrome2Using2Pointer("aaaavvv"));

        }




    // 1. using loop
    public static boolean checkPalindromeString(String str) {
        StringBuffer rev =  new StringBuffer();
        for (int i = str.length()-1; i >= 0; i--) {
            rev.append(str.charAt(i));
        }
        if( str.equals(rev.toString()) ){
            return true;
        } return false;
    }
// Using Two Pointer
public static boolean checkPalindromeStringUsingTwoPointer(String str) {
    int left = 0;
    int right = str.length() - 1;
    while (left < right) {
        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }
        left++;
        right--;
    }
    return true;
}

    static String reverseString(String str) {
        int left = 0;
        int right = str.length() - 1;

        StringBuilder sb = new StringBuilder(str);

        while (left < right) {
            char leftChar =  str.charAt(left);
            sb.setCharAt( left ,  str.charAt(right));
            sb.setCharAt( right ,  leftChar);
            left++;
            right--;
        }
        return new String(sb);
    }

    /**
     * Merge two sorted arrays
     * arr1= {1,2,10}
     * arr2= {4,6,12}
     *
     */
//    static void mergeTwoSortedArray(int arr1[] , int arr2[]) {
//        int first = 0;
//        int second = 0;
//        while (first < arr1.length && second < arr2.length) {
//            if (arr1[first] < arr2[second] ) {
//
//            }else if (arr1[first] == arr2[second]) {
//
//            }
//        }


        public static int[] twoSum1(int[] arr, int target) {
            for (int i = 0; i < arr.length; i++) {
                for (int j = i+1; j < arr.length; j++) {
                    if(arr[i] + arr[j] == target){
                        return new int[]{i,j};
                    }
                }
            }
            return new int[]{};
        }

    public static int[] twoSumUsingHashMap(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(arr[i], i);
        }
        return new int[]{-1, -1};
    }

    public static int[] twoSumUsingTwoPointer(int[] arr, int target) {

            int l = 0;
            int r  = arr.length - 1;

            while (l < r) {
                if( arr[r] + arr[l]  == target ){
                    return new int[]{l,r};
                }else if( arr[l] + arr[r] < target){
                    l++;
                }else{
                    r--;
                }
            }
        return new int[]{-1,-1};
    }

/**
 Remove duplicates from sorted array
 */

static int[] removeDuplicate(int[] arr) {

    Set<Integer> set = new HashSet<>();
    for (int i = 0; i < arr.length; i++) {
       set.add(arr[i]);
    }
    return set.stream().mapToInt(x -> x).toArray();
}


    /**
     * 1, 1, 1, 2, 2, 3, 4, 4, 4 :: 1, 2, 3, 4
     * @param arr
     * @return
     */
    static int[] removeDuplicateUsingTwoPointer(int[] arr) {
            int first = 0;
            int second = 1;

        for (int i = 1; i < arr.length; i++) {
            if( arr[first] == arr[second]){
                second++;
            }else{
                first++;
                arr[first] = arr[second];
                second++;
            }
        }
        int uniqueArr[] = new int[first+1];

        for (int i = 0; i <= first; i++) {
            System.out.println(arr[i]);
        }

        return uniqueArr;
    }

    /**
     * Move zeros to end
     * 1, 0, 0, 2, 0, 0, 4, 4, 4
     */
    static int[] moveZerosToEndNaive(int[] arr) {
        int temp[] = new int[arr.length];
        int nonzeroElements = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] != 0){
                temp[nonzeroElements] = arr[i];
                nonzeroElements++;
            }
        }

        for(int i = 0; i < nonzeroElements; i++) {
            arr[i] = temp[i];
        }
        for (int i = nonzeroElements; i < arr.length; i++) {
            arr[i] = 0;
        }
        return arr;
    }


    /**
     * Move zeros to end
     * 1, 0, 0, 2, 0, 0, 4, 4, 4
     */
    static void moveZerosToEndTwoPointerWithSwap(int[] arr) {
        int nextNonZeroPosition = 0;
        for(int currentIndex = 0; currentIndex < arr.length; currentIndex++) {
            if (arr[currentIndex] != 0) {
                // Swap only if needed
                int temp = arr[currentIndex];
                arr[currentIndex] = arr[nextNonZeroPosition];
                arr[nextNonZeroPosition] = temp;

                nextNonZeroPosition++;
            }
        }
    }

    static void moveZerosToEndTwoPointer2(int[] arr) {
        int nextNonZeroPosition = 0;
        for(int currentIndex = 0; currentIndex < arr.length; currentIndex++) {
            if (arr[currentIndex] != 0) {
                // bring all non-zero to front
                arr[nextNonZeroPosition] = arr[currentIndex];
                nextNonZeroPosition++;
            }
        }
        // fill remaining elements with 0
        for( ; nextNonZeroPosition < arr.length ;  nextNonZeroPosition++) {
            arr[nextNonZeroPosition] = 0;
        }
    }

    /**
     * Valid Palindrome II (remove 1 char)
     * @param arr
     */
    static boolean validPalindrome2Naive(String str) {
        if(checkPalindromeStringUsingTwoPointer(str)){
            return true;
        }
        for (int i = 0; i < str.length(); i++) {

            String newString = str.substring(0, i ) + str.substring(i + 1, str.length());
            if(checkPalindromeStringUsingTwoPointer(newString)){
                return true;
            }

        }
        return false;
    }

    public static boolean validPalindrome2Using2Pointer(String str) {

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if(str.charAt(left) != str.charAt(right)){
               return isPalindrome(str , left+1 ,right ) ||  isPalindrome(str , left ,right-1 );
            }
            left++;
            right--;
        }
        return true;
    }

    private static boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
} // class end
