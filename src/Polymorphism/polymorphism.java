package Polymorphism;

class methodOverloading {
    int add(int a , int b){
        return a+b;
    }
    int add(int a, int b , int c){
        return a+b+c;
    }
    double add(double a , double b){
        return a+b;
    }
    double add(int a , double b){
        return a+b;
    }}
class main{

    public static void main(String[] args) {
         methodOverloading m = new methodOverloading();
       int a = m.add(10,20);
        System.out.println(a);
    }
}

class MethodOverloadingByDatatypes {
    void show(long a){
        System.out.println("shravani");

    }
    void show(float a){
        System.out.println("shravanibhavsar");
    }
}
class main2{
    public static void main(String[] args) {
        MethodOverloadingByDatatypes a= new MethodOverloadingByDatatypes();
        a.show(1000);
    }
}