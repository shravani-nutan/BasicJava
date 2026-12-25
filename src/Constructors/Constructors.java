package Constructors;


//    no argument constructor
class Mobile {
    String brand;
    double price;

    Mobile() {
        this.brand = "APPLE";
        this.price = 100000;
    }

    public static void main(String[] args) {
        Mobile s1 = new Mobile();
        System.out.println(s1.brand);
        System.out.println(s1.price);
    }
}

    //parameterized constructor
    class Employee {
        String name;
        int salary;

        Employee(String name, int salary) {
            this.name = name;
            this.salary = salary;
        }

        public static void main(String[] args) {
            Employee e1 = new Employee("shravani", 10000);
            System.out.println(e1.name);
            System.out.println(e1.salary);

        }
    }
//    constructor overloading using this keyword

    class Rectangle {
        int length, width;

        int area() {
            return length * width;
        }

        Rectangle() {
            this.length = 1;
            this.width = 1;
        }

        Rectangle(int length, int width) {
            this.length = length;
            this.width = width;

        }

        public static void main(String[] args) {
            Rectangle r1 = new Rectangle();
            Rectangle r2 = new Rectangle(20, 30);
            System.out.println(r1.area());
            System.out.println(r2.area());

        }
    }

    //    constructor-chaining
    class Student {
        String name;
        int age;

        Student() {
//            call another constructor of the same class that accepts a String argument
            this("unknown");
            System.out.println("no-arg constructor");

        }

        Student(String name) {
            this.name = name;
            System.out.println("name constructor");
        }

        public static void main(String[] args) {
            Student s = new Student();
            System.out.println(s.name);
        }


    }

    //    using this keyword
    class Book {
        String title;
        int price;

        Book(String title, int price) {
            this.title = title;
            this.price = price;
        }

        public static void main(String[] args) {
            Book b = new Book("Rich dad poor dad", 500);
            System.out.println(b.title);
            System.out.println(b.price);

        }
    }

    //constructor chaining
    class Farm {
        String crop;
        String place;

        Farm() {
            this("Wheat", "parbhani");

            System.out.println("constructor called using this");
        }

        Farm(String crop, String place) {
            this.crop = crop;
            this.place = place;
            System.out.println("parameterized constructor");
        }

        public static void main(String[] args) {
            Farm f = new Farm();
            System.out.println(f.crop);
            System.out.println(f.place);
        }
    };

//    using super keyword
class Parent{
    Parent(){
        // super(); // This statement calls Object class constructor.
        System.out.println("im parent");
    }
    public static class Child extends Parent{
        Child(){
            // super(); // This statement calls parent class constructor.
            System.out.println("in child");
        }
        public static void main(String[] args) {
            Child c = new Child();
        }
    }
};

//copy constructor
class CopyCon{
    String name;
    int age;
//    parameterized
    CopyCon(String name,int age){
        this.name=name;
        this.age=age;
    }
//    copy
    CopyCon(CopyCon c){
        this.name=c.name;
        this.age=c.age;
    }
    public static void main(String[] args) {
        CopyCon c2=new CopyCon("shravani",22);
        CopyCon c3=new CopyCon(c2);
        System.out.println(c2.name +c2.age );System.out.println(c3.name +c3.age );
    }
}



