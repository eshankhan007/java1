package Exception;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class ExceptionTests {

    public static void main(String[] args) {

        C c = new C();
        B b = c;
        C c1 = (C) b;

         c1.m1();


    }
}

 class A {
    A(){
        System.out.println("A() constructor");

    }

    public void m1() {
        System.out.println("A : m1()");
    }

}

class B extends A {

    B(){
        System.out.println("B() constructor");
    }
    public void m1()  {
        System.out.println("B : m1()");
    }
}


class C extends B {

    C(){
        System.out.println("C() constructor");
    }
    public void m1()  {
        System.out.println("C : m1()");
    }
}
