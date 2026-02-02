package StreamsInJava;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Users{
    String username;
    boolean active;
    int age;
    String email;

    Users(String username, boolean active, int age, String email){
        this.username = username;
        this.active = active;
        this.age = age;
        this.email = email;
    }


    public String getUsername(){
        return this.username;
    }
    public boolean isActive(){
        return this.active;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public void setActive(boolean active){}

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

//    @Override
//    public String toString() {
//        return "Users{" +
//                "username='" + username + '\'' +
//                ", active=" + active +
//                ", age=" + age +
//                ", email='" + email + '\'' +
//                '}';
//    }
}
public class StreamsTest1 {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);

        List<Users> users = new ArrayList<>();
        users.add(new Users("user1", true, 30 , "user1@gmail.com")  );
        users.add(new Users("user2", false, 33, "user2@gmail.com"));
        users.add(new Users("user3", true, 22 , "user3@gmail.com")  );
        users.add(new Users("user4", false, 11, "user4@gmail.com"));
        users.add(new Users("user5", true, 18 , "user5@gmail.com")  );
        users.add(new Users("user6", false, 44, "user6@gmail.com"));
        users.add(new Users("user7", true, 77 , "user7@gmail.com")  );
        users.add(new Users("user8", false, 88, "user8@gmail.com"));
        users.add(new Users("user9", true, 32 , "user9@gmail.com")  );
        users.add(new Users("user10", false, 56, "user10@gmail.com"));


        System.out.println("sfa"+users);

        /**
         * Even Squares : From a list of integers, return squares of even numbers.
         */
//        List<Integer> collect = list.stream()
//                .filter(x -> x % 2 == 0)
//                .map(x -> x * x)
//                .collect(Collectors.toList());
//        System.out.println(collect);


        /**
         * 2.  Get uppercase names of active users.
         */

//        List<String> collect1 = users.stream()
//                .filter(Users::isActive)
//                .map(Users::getUsername)
//                .map(String::toUpperCase)
//                .collect(Collectors.toList());
//
//        System.out.println(collect1);


        /**
         *  Extract email IDs of users with age > 30.
         */

        List<String> collect2 = users.stream()
                .filter(user -> user.getAge() > 30)
                .map(Users::getEmail)
                .collect(Collectors.toList());

        System.out.println("emails: "+collect2);

        List<String> strList =  new ArrayList<>();
        strList.add("Eshan");
        strList.add("Eshan");
        strList.add("ABC");
        strList.add("ABC");
        strList.add("A");
        strList.add("AB");
        strList.add("AB");
        strList.add("ABCD");
        strList.add("ABCD");
        strList.add("ABCD");

        strList.stream()
                .filter(s -> s.length() > 3)
                .map(String::length)
                .distinct()
                .forEach(System.out::println);


        /**
         * Mask phone numbers except last 4 digits.
         *
         */

        List<Long> listOfInts = new ArrayList<>();
        listOfInts.add(9876541234L);
        listOfInts.add(2964584321L);
        listOfInts.add(2431252345L);
        listOfInts.add(2876545432L);
        listOfInts.add(8276548765L);
        listOfInts.add(8726547890L);

        List<String> collect = listOfInts.stream()
                .map(i -> Long.toString(i))
                .filter(s -> s.length() >= 10)
                .map(p -> "******" + p.substring(6))
                .collect(Collectors.toList());

        System.out.println(collect);


    }







}
