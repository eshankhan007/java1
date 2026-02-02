package DSA.one;

public class Strings {
    public static void main(String[] args) {
        String str = "ABCDEFG";
        System.out.println(str);
        int length =  str.length();
        System.out.println(length);
        String extractedString = str.substring(3); //start with index 3 to rest of the string
        System.out.println("extractedString: "+extractedString);


        System.out.println(str.substring(0,2));
        System.out.println(str.substring(1,3));
        System.out.println(str.substring(3,6));




    }
}
