package SlidingWindow;

import java.util.*;

public class SlidingWindow1 {
    public static void main(String[] args) {
//        System.out.println("maxSumOfSubArrayOfSizeK: " + maxSumOfSubArrayOfSizeK(new int[]{1, 4, 6, 8, 2, 5}, 2));
//        System.out.println("minSumOfSubArrayOfSizeK: " + minSumOfSubArrayOfSizeK(new int[]{1, 4, 6, 8, 2, 5}, 2));
//
//
//        System.out.println("maxSumOfSubArrayOfSizeKUsingSlidingWindow1: " + maxSumOfSubArrayOfSizeKUsingSlidingWindow1(new int[]{1, 4, 6, 8, 2, 5}, 2));
//        System.out.println("minSumOfSubArrayOfSizeKUsingSlidingWindow: " + minSumOfSubArrayOfSizeKUsingSlidingWindow(new int[]{1, 4, 6, 8, 2, 5}, 2));

//        Input: arr[] = [-8, 2, 3, -6, 10] , k = 2
//    Output: [-8, 0, -6, -6]
        List<Integer> integers = firstNegInt(new int[]{-8, 2, 3, -6, 10}, 2);
        System.out.println(Arrays.toString(integers.toArray()));
    }

    /**
     * Maximum sum of a subarray of size k
     * 0 1 2 3 4 5 :: 6
     * 0 1 2 3 4   :: n-k :: 4 :: +1
     * 0 1 2 3 4 5
     * 0 1 :: 5
     * 1 2 :: 10
     * 2 3 :: 14
     * 3 4 :: 10
     * 4 5 :: 7
     */
    public static int maxSumOfSubArrayOfSizeK(int arr[] , int k) {
        int n = arr.length;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < n-k+1; i++) {
            int currSum = 0;
            for (int j = i; j < i+k; j++) {
                currSum = currSum + arr[j];
                System.out.println("currSum: "+currSum);
            }
            maxSum = Math.max(maxSum, currSum);

        }
        return maxSum;
    }

    /**
     * arr : new int[]{1, 4, 6, 8, 2, 5}
     * k = 2
     *
     * @param arr
     * @param k
     * @return
     */
//    public static int maxSumOfSubArrayOfSizeKUsingSlidingWindow2(int arr[] , int k) {
//        int left = 0 , right = 0;
//        int n = arr.length;
//        int windowSum = 0;
//
//        while (right < n) {
//            windowSum = windowSum + arr[right];
//
//            if (right - left + 1 < k) {
//                right++; // expand window
//            }else if(right - left + 1 == k){
//                // 1 PROCESS ANSWER HERE
//                // e.g., store max/min/ count etc.
//                Math.max(windowSum);
//                 windowSum = windowSum - arr[left];
//                 left++;
//                 right++;
//            }
//
//        }
//
//
//
//    }

    public static int maxSumOfSubArrayOfSizeKUsingSlidingWindow1(int arr[] , int k) {
        int n = arr.length;
        if (n < k) return -1;

        int windowSum = 0;
        // find sum of first window
        for (int i = 0; i < k; i++) {
            windowSum = windowSum + arr[i];
        }

        int maxSum = windowSum;

        // Slide the window
        for(int i = k; i < n; i++) {
            windowSum = windowSum + arr[i] - arr[i-k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }



    public static int minSumOfSubArrayOfSizeK(int arr[] , int k) {
        int n = arr.length;
        int minSum = Integer.MAX_VALUE;
        for (int i = 0; i < n-k+1; i++) {
            int currSum = 0;
            for (int j = i; j < i+k; j++) {
                currSum = currSum + arr[j];
                System.out.println("currSum: "+currSum);
            }
            minSum = Math.min(minSum, currSum);

        }
        return minSum;
    }


    public static int minSumOfSubArrayOfSizeKUsingSlidingWindow(int arr[] , int k) {
        int n = arr.length;
        if (n < k) return -1;

        int windowSum = 0;
        // find sum of first window
        for (int i = 0; i < k; i++) {
            windowSum = windowSum + arr[i];
        }

        int minSum = windowSum;

        // Slide the window
        for(int i = k; i < n; i++) {
            windowSum = windowSum + arr[i] - arr[i-k];
            minSum = Math.min(minSum, windowSum);
        }
        return minSum;
    }

//    Given an array arr[]  and a positive integer k, find the first negative integer for each and every window(contiguous subarray) of size k.
//
//    Note: If a window does not contain a negative integer, then return 0 for that window.
//
//    Examples:
//
//    Input: arr[] = [-8, 2, 3, -6, 10] , k = 2
//    Output: [-8, 0, -6, -6]
//    Explanation:
//    Window [-8, 2] First negative integer is -8.
//    Window [2, 3] No negative integers, output is 0.
//    Window [3, -6] First negative integer is -6.
//    Window [-6, 10] First negative integer is -6.


    static List<Integer> firstNegInt(int arr[], int k) {

        int left = 0, right = 0;
        Queue<Integer> q = new LinkedList<>();
        List<Integer> res = new ArrayList<>();

        while(right < arr.length){
            //Edge Case for first window
            if(arr[right] < 0)
            {
                q.offer(arr[right]);
            }

            if(right -left + 1 < k){ // expanding the window
                right++;

            }else{
                //
                if(q.isEmpty()){
                    res.add(0);
                }else{
                    res.add(q.peek());
                }

                if(!q.isEmpty()  && q.peek() == arr[left] ) {
                    q.poll();
                }
                left++;
                right++;
            }

        }
        return res;

    }

}
