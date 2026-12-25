package Abstraction;

//code 1
abstract class Shape {
    void display() {
        System.out.println("calculating area...");
    }

    abstract double calculateArea();

}

class Circle extends Shape {
    int radius;
    double area;

    Circle(int radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        area = Math.PI * radius * radius;
        return area;
    }
}

class Rectangle extends Shape {
    int length, bredth;
    double area;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.bredth = breadth;
    }

    double calculateArea() {
        area = length * bredth;
        return area;
    }

}

public class Basic_Abstraction {
    static void main(String[] args) {
        Circle c = new Circle(15);
        Rectangle R = new Rectangle(10, 20);
        System.out.println(c.calculateArea());
        System.out.println(R.calculateArea());
    }
}


//constructor and abstraction
abstract class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println(name);
        System.out.println(id);
    }
}

class FullTimeEmployee extends Employee {
    int salary;

    FullTimeEmployee(String name, int id, int salary) {
        super(name, id);
        this.salary = salary;
    }

    double calculateSalary() {
        salary = salary / 12;
        return salary;
    }
}

class partTimeEmployee extends Employee {
    int salary, hourly_rate, working_hour;

    partTimeEmployee(String name, int id, int hourly_rate, int working_hour) {
        super(name, id);
        this.hourly_rate = hourly_rate;
        this.working_hour = working_hour;
    }

    @Override
    double calculateSalary() {
        salary = hourly_rate * working_hour;
        return salary;
    }

    static void main(String[] args) {
        FullTimeEmployee f = new FullTimeEmployee("shravani", 1234, 40000000);
        partTimeEmployee p = new partTimeEmployee("nutan", 12345, 6, 4);
        System.out.println(f.calculateSalary());
        f.displayDetails();
        System.out.println(p.calculateSalary());
        p.displayDetails();
    }
}

//runtime polymorphism method overriding with abstraction
abstract class Bank {
    void DisplayBankName() {
        System.out.println("wecome to banking system");
    }

    double interest;

    Bank(double interest) {
        this.interest = interest;
    }

    abstract void getInterest();
}

class SBI extends Bank {
    void getInterest() {
        System.out.println(interest);
    }

    SBI() {
        super(6.5);
    }

}

class HDFC extends Bank {
    void getInterest() {
        System.out.println(interest);
    }

    HDFC() {
        super(7.0);
    }

}

class ICICI extends Bank {
    void getInterest() {
        System.out.println(interest);
    }

    ICICI() {
        super(7.5);
    }

    static void main(String[] args) {
     Bank b;
     b= new SBI();
        b.DisplayBankName();
        b.getInterest();
     b=new HDFC();
        b.DisplayBankName();
        b.getInterest();
     b=new ICICI();
        b.DisplayBankName();
        b.getInterest();
    }
}
//interface+Abstraction
interface Payment{
    abstract void pay();
}