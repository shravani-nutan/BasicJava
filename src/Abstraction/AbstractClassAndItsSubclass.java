package Abstraction;

abstract class myTest {
    abstract void calculate(int a, int b);
}

abstract class test2 {
    abstract void show();
}

class Addition extends myTest {
    void calculate(int a, int b) {
        int x = a + b;
        System.out.println(x);
    }

    void show() {
        System.out.println("shravani");
    }
}

class substraction extends myTest {
    void calculate(int a, int b) {
        int y = a - b;
        System.out.println(y);
    }

    void show() {
        System.out.println("premchand");
    }
}

class multiplication extends myTest {
    void calculate(int a, int b) {
        int z = a * b;
        System.out.println(z);
    }

    void show() {
        System.out.println("bhavsar");
    }
}

public class AbstractClassAndItsSubclass {
    static void main(String[] args) {
        Addition A = new Addition();
        substraction s = new substraction();
        multiplication m = new multiplication();
        A.calculate(10, 20);
        s.calculate(400, 200);
        m.calculate(14, 20);
        A.show();
        s.show();
        m.show();
    }
}

// code 2 :
abstract class hello {
    void msg1() {
        System.out.println("msg 1");
    }

    abstract void msg2();
}

class test extends hello {
    void msg2() {
        System.out.println("msg 2");
    }
}

class main {
    static void main(String[] args) {
        test t = new test();
        t.msg1();
        t.msg2();
    }
}

//code 3
abstract class AbstractClass {
    AbstractClass() {
        System.out.println("constructor");
    }

    void meth1() {
        System.out.println("instance method");
    }

    static void meth2() {
        System.out.println("static method");
    }

    int x = 10;

    //    data member
    abstract void msg();
}

class test1 extends AbstractClass {
    test1() {
        System.out.println("test 1 ka constructor");
    }

    void msg() {
        System.out.println("abstruct method");
    }
}

class main2 {
    static void main(String[] args) {
        test1 t = new test1();
//        constructor of abstract class >> constructor of test1 class >> meth1 >>meth2 >>variable>>abstract method ;
        t.meth1();
        t.meth2();
        System.out.println(t.x);
        t.msg();
    }
}

//code 3
abstract class vehicle {
    int no_of_tyers;

    void displayTyres() {
        System.out.println(no_of_tyers);
    }

    abstract void start();
}

class car extends vehicle {
    car() {
        no_of_tyers = 4;
    }
void show(){
    System.out.println("hi");
}
    void start() {
        System.out.println("start it !");
    }
}

class bike extends vehicle {
    bike() {
        no_of_tyers = 2;
    }

    void start() {
        System.out.println("bike start it is!");
    }
}
class main3{
    static void main(String[] args) {
        vehicle v = new car();
        v.start();
        v.displayTyres();

        System.out.println();
        vehicle v1 = new bike();
        v1.start();
        v1.displayTyres();
    }
}
//code 4
abstract class Animal{
    abstract void makesound();
    void sleep(){
        System.out.println("Animal is sleeping");
    }
}
class Dog extends Animal{
    void makesound(){
        System.out.println("bhaaw bhaww");
    }
}
class Cat extends Animal{
    void makesound(){
        System.out.println("meow meow");
    }
}
class main4{
    static void main(String[] args) {
        Animal A = new Dog();
        Animal A1= new Cat();
        A.makesound();
        A.sleep();
        A1.makesound();
        A1.sleep();
    }
}
