package Inheritance;

class OneToOnePassport {
    private int passportNo;

    public int getPassportNo() {
        return passportNo;
    }

    public void setPassportNo(int passportNo) {
        this.passportNo = passportNo;
    }
}

class password {
    private String name;
    private OneToOnePassport passport;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public OneToOnePassport getOneToOnePassport() {
        return passport;
    }

    public void setOneToOnePassport(OneToOnePassport passport) {
        this.passport = passport;
    }
}
//code 2

class Address {
    private String street;
    private String city;
    private String state;
    private String zipcode;

    public Address(String street, String city, String state, String zipcode) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipcode = zipcode;
    }

    public String getAddressInfo() {
        return street + city + state + zipcode;
    }
}

class person {
    private String name;
    private Address address;

    public person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public String getInfo() {
        return name + address.getAddressInfo();
    }
}

class main {
    static void main(String[] args) {
        Address a = new Address("subhashroad", "parbhani", "maharashtra", "431401");
        person p = new person("shravani", a);
        System.out.println(p.getInfo());
    }
}
//code 3 association

class Engine{
    private String type;
    public Engine(String type){
        this.type=type;
    }
    void start(){
        System.out.println("vroom vroom");
    }
    void stop(){
        System.out.println("stoppppp mf");
    }
}
class Car{
    private String model;
    private Engine engine;
    public Car(String model, Engine engine){
        this.model=model;
        this.engine=engine;
    }
    void startCar(){
        engine.start();
        System.out.println("start the car");
    }
    void stopCar(){
        engine.stop();
        System.out.println("stop the car");
    }
}
class main2{
    static void main(String[] args) {
        Engine e = new Engine("v6");
        Car c= new Car("bmw",e);
        c.startCar();
        e.start();
        c.stopCar();
    }
}
//aggregation
class football {
    private String type;
    private String size;
    private String weight;

    public football(String type, String size, String weight) {
        this.size = size;
        this.type = type;
        this.weight = weight;
    }
    public String getType() {
        return type;
    }
    public void setType() {
        this.type = type;
    }
    public String getSize() {
        return size;
    }
    public void setSize() {
        this.size = size;
    }
    public String getWeight() {
        return weight;
    }
    public void setWeight() {
        this.weight = weight;
    }
}
class footballPlayer{
    private String name;
    private football football;
    public footballPlayer(String name, football football){
        this.name=name;
        this.football=football;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public football getFootball(){
        return football;
    }
    public void setFootball(football football){
        this.football=football;
    }

    public static void main(String[] args) {
        football f= new football("Association","60 70","430");
        footballPlayer p = new footballPlayer("shravani",f);
        System.out.println(p.getName()+p.getFootball().getType());
    }
}
//    code 3
class calculator{
    int calArea(int length,int breadth){
        return (length*breadth);
    }
}
class Rectangle{
    calculator cal;

    int area(int length,int bredth){
        cal = new calculator();
        int arearec = cal.calArea(length,bredth);
        return arearec;
    }
}
class test{
    static void main(String[] args) {
        Rectangle rec  = new Rectangle();
        int result = rec.area(25,60);
        System.out.println(result);

    }
}
//composition

