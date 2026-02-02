package StreamsInJava;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Pattern0StreamFactoryMethods {
    public static void main(String[] args) {
        Stream<Integer> s=Stream.of(99,999,9999,99999);
        s.forEach(System.out:: println);

        Double[] d={10.0,10.1,10.2,10.3};
        Stream<Double> s1=Stream.of(d);

        s1.forEach(System.out :: println);


        List<String> cityList = Arrays.asList("Bangalore", "Delhi", "Indore", "Bhopal", "Mumbai");

        String strJoin1  = cityList.stream()
                .collect(Collectors.joining()); // 1. Direct use of Join

        System.out.println("strJoin1 : "+strJoin1);

        String strJoin2  = cityList.stream()
                .collect(Collectors.joining(", ")); //2.  join with delimeter

        System.out.println("strJoin2 : "+strJoin2);

        String strJoin3  = cityList.stream()
                .collect(Collectors.joining(", " , "{" , "}")); // 3. join with delimeter and prefix and suffix

        System.out.println("strJoin3 : "+strJoin3);

    }


}
