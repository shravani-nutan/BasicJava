package Inheritance;

//hierarchy => static block , instance block , constructor , a , b;
class Hierarchy {
    int a = 10;

    Hierarchy() {
        System.out.println("constructor");
    }

    static {
        System.out.println("static initialization block");
    }

    {
        System.out.println("instance block");
    }
}

class B extends Hierarchy {
    int b = 100;
}

public class Inheritance {
    public static void main(String[] args) {
        B obj = new B();

        System.out.println(obj.a);
        System.out.println(obj.b);
    }
}
//
class StaticOperations {
    int a = 10;
    static int b = 30;

    static void show() {
        System.out.println("static method of A");
    }

    void display() {
        System.out.println("non static method of A");
    }
}

class B2 extends StaticOperations {
    //    variable hiding ..child class hides variable of parent class
    static int a = 20;
    int b = 40;
//    static methods can not be overridden
//    void show(){
//        System.out.println("non-static method of class B");
//    }

    //    static method can not override instance methods in parent class
//    static void display(){
//        System.out.println("static method of B");
//    }
    public static void main(String[] args) {
        B2 obj = new B2();
        System.out.println(obj.a);
        System.out.println(obj.b);
    }

}


//inheritance with multiple subclasses
class InheritanceWithMultipleSubclass {
    String brand;

    InheritanceWithMultipleSubclass(String brand) {

        this.brand = brand;
    }

    void honk() {
        System.out.println("honk honk");
    }
}

class child1 extends InheritanceWithMultipleSubclass {

    String model;

    child1(String brand, String model) {
        super(brand);
        this.model = model;
    }
}

class child2 extends InheritanceWithMultipleSubclass {
    String name;

    child2(String brand, String name) {
        super(brand);
        this.name = name;
    }

    public static void main(String[] args) {
        child2 c = new child2("tata", "tata900");
        child1 c1 = new child1("bmw", "Alpipna");

        c.honk();
        c1.honk();

    }
}


//subclass with same name of methods in parent ana d child access using super()
class Parent {
    void show() {
        System.out.println("parent class method");
    }
}

class Child extends Parent {
    @Override
    void show() {
        super.show();
        System.out.println("child class method");
    }
}

class TestSuper {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.show();
    }
}

//default => within same pkg
//private => non-inheritable
//protected => same pkg + derived classes outside pkg only with inheritance
//public =>accessible anywhere
class AccessMods{
    public int A=10;
    private int B=20;
    int c = 30;
    protected int D =40;
}
class Child3 extends AccessMods{
    int i =0;
}
class TEst{
    static void main(String[] args) {
        Child3 c = new Child3();
        System.out.println(c.A);
        System.out.println(c.c);
        System.out.println(c.D);
    }

}

