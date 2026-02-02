package StreamsInJava;

import java.util.*;
import java.util.stream.*;

public class Pattern5GroupingBy {
    public static void main(String[] args) {
//        Map<String, List<Integer>> numbers = new HashMap<>();
//
//        numbers.put("First", Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20));
//        numbers.put("Second", Arrays.asList(100,101,102,103,104,105,106,107,108,109,110,111,112,113,114,115,116,117,118,119,120));
//        numbers.put("Third", Arrays.asList(201,202,203,204,205,206,207,208,209,210,211,212,213,214,215,216,217,218,219,220));

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20);

        Map<String, List<Integer>> map =  numbers
                        .stream()
                        .collect(Collectors.groupingBy(n -> n % 2 == 0 ? "EVEN" : "ODD" ));


        System.out.println(map);


    }

}
