package Kadence;

public class KadenceAlgo {

    public static void main(String[] args) {
        System.out.println("maxSubArraySumUsingKadens(new int[]{2, 1, -5, 7, 1}): "+maxSubArraySumUsingKadens(new int[]{2, 1, -5, 7, 1}));

    }
    public static int maxSubArraySumUsingKadens(int[] arr) {
        int maxEnding = arr[0];
        int res = arr[0];
        for (int i = 1; i < arr.length; i++) {
            // Either extend the previous subarray or start
            // new from current element
            maxEnding = Math.max(arr[i], maxEnding + arr[i]);

            // Update result if the new subarray sum is larger
            res = Math.max(res, maxEnding);
        }
        return res;
    }
}
