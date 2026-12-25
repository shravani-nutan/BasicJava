package Inheritance;


class SingleLevel {
    void show() {
        System.out.println("only superclasss");
    }
}

class SingleLevelChild extends SingleLevel {
    void tell() {
        System.out.println("only subclass");
    }
}

class Multilevel extends SingleLevelChild {
    void view() {
        System.out.println("multilevel inheritance");
    }
}

public class TypesOfInheritance {
    static void main(String[] args) {
        SingleLevelChild c = new SingleLevelChild();
        c.show();
        c.tell();
        Multilevel m = new Multilevel();
        m.show();
        m.tell();
        m.view();
    }
}

//multilevel inheritance using interfaces
interface Printable {
    void print();
}

interface Showable {
    void show();
}

class A implements Printable, Showable {
    public void print() {
        System.out.println("printable");
    }

    public void show() {
        System.out.println("Showable");
    }

    public static void main(String[] args) {
        A obj = new A();
        obj.print();
        obj.show();
    }
}

//hierarchical inheritance
class parent {
    void outit() {
        System.out.println("i am parent");
    }
}

class Child1 extends parent {
    void out2() {
        System.out.println("im first child");
    }
}

class Child2 extends parent {
    void out3() {
        System.out.println("im second child");
    }
}

class hierarchical {
    static void main(String[] args) {
        Child1 c = new Child1();
        Child2 d = new Child2();
        c.outit();
        c.out2();
        d.outit();
        d.out3();
    }
}

//hybrid interference using interfaces
interface parent1 {
    void methodA();
}

interface parent2 extends parent1 {
    void methodB();
}

interface parent3 extends parent1 {
    void methodC();
}

class D implements parent2, parent3 {
    public void methodA() {
        System.out.println("parent method");
    }

    public void methodB() {
        System.out.println("child1 method");
    }

    public void methodC() {
        System.out.println("child2 method");
    }

    static void main(String[] args) {
        D obj = new D();
        obj.methodA();
        obj.methodB();
        obj.methodC();
    }
}
