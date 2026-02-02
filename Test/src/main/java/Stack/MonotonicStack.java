package Stack;

import java.util.Arrays;
import java.util.Stack;

public class MonotonicStack {

    public static void main(String[] args) {

        /*  1. Previous Greater */

//        int[] arr = new int[]{10, 4, 2, 20, 40, 12}; //Output: [-1, 10, 4, -1, -1, 40]
//        int res[] = prviousGreaterElements(arr);
//        Arrays.stream(res).forEach(e -> System.out.print(e+", "));

        /*   2. previousSmallerElements */
//        int[] arr = new int[]{3, 10, 2, 7 }; // Output : [-1, 1, 1]
//        int previousSmaller[] = previousSmallerElements(arr);
//        Arrays.stream(previousSmaller).forEach(e -> System.out.print(e+", "));



        /*   3. Next Smaller   */
//        int[] arr3 = new int[]{4, 8, 5, 2, 25}; // Output: [2, 5, 2, -1, -1]
//        int[] nextSmallerArr = nextSmallerElements(arr3);
//        Arrays.stream(nextSmallerArr).forEach(e -> System.out.print(e+", "));


        /*   4. Next Greater   */
        int[] arr4 = new int[]{6, 8, 0, 1, 3};    //Output: [8, -1, 1, 3, -1]
        int[] nextGreaterArr = nextGreaterElements(arr4);
        Arrays.stream(nextGreaterArr).forEach(e -> System.out.print(e + ", "));


    }


    /**
     * Input   [10, 4, 2, 20, 40, 12 ]
     * Output: [-1, 10, 4, -1, -1, 40 ]
     *
     * @param arr
     * @return
     */
    public static int[] prviousGreaterElements(int arr[]) {

        int res[] = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for (int i = 1; i < arr.length; i++) {

            while (!st.isEmpty() && st.peek() <= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                res[i] = -1;
            } else {
                res[i] = st.peek();
            }
            st.push(arr[i]);
        }
        return res;
    }

    /**
     * input    :  1, 3, 2, 4
     * output   : -1, 1, 1, 2
     *
     *
     */
    public static int[] previousSmallerElements(int arr[]) {
        int res[] = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < arr.length; i++) {

            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                res[i] = -1;
            } else {
                res[i] = st.peek();
            }
            st.push(arr[i]);
        }
        return res;
    }


    public static int[] nextSmallerElements(int arr[]) {
        int n = arr.length;
        int res[] = new int[n];
        Stack<Integer> st = new Stack<>();

        // push last array element into the stack
        st.push(arr[n - 1]);

        // push last result value to -1
        res[n - 1] = -1;

        for (int i = n - 2; i >= 0; i--) {

            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                res[i] = -1;
            } else {
                res[i] = st.peek();
            }
            st.push(arr[i]);
        }
        return res;
    }

    /**
     * nextGreaterElements
     * input : [ 1, 3, 2, 4 ]
     * output: [ 3, 4, 4, -1 ]
     * <p>
     * 4
     * 2
     * 3
     * 1
     * ---
     * <p>
     * <p>
     * <p>
     * 4
     *
     * @param arr
     * @return
     */

    public static int[] nextGreaterElements(int arr[]) {
        int n = arr.length;
        int res[] = new int[n];
        Stack<Integer> st = new Stack<>();

        // push last array element into the stack
        st.push(arr[n - 1]);

        // push last result value to -1
        res[n - 1] = -1;

        for (int i = n - 2; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() <= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                res[i] = -1;
            } else {
                res[i] = st.peek();
            }
            st.push(arr[i]);
        }

        return res;
    }
}
