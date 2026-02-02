package Recursion;

public class TreeBasedRecursion {
    public static void main(String[] args) {

        generateSubSet("AB",0,"");
//        generateBinary(3, "");
//        generateBinaryUsingCharArr(new char[3], 0);

    }

    public static void generateSubSet(String s, int index, String curr){

        if(index == s.length()){
            System.out.println(curr);
            return;
        }

        // Include Current Char
        generateSubSet(s,index+1,curr+ s.charAt(index));
        //Exclude Current Char
        generateSubSet(s,index+1,curr);
    }
    public static void generateBinary(int n, String curr) {
        // Base case
        if (curr.length() == n) {
            System.out.println(curr);
            return;
        }

        // Recursive calls (choices)
        generateBinary(n, curr + "0");
        generateBinary(n, curr + "1");
    }

    public static void generateBinaryUsingCharArr(char[] arr, int index) {
        if (index == arr.length) {
            System.out.println(new String(arr));
            return;
        }

        arr[index] = '0';
        generateBinaryUsingCharArr(arr, index + 1);

        arr[index] = '1';
        generateBinaryUsingCharArr(arr, index + 1);
    }


}
