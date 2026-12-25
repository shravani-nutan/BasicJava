package Inheritance;
//usesA relationship - dependancies
class UsesA{
    void show(){
        System.out.println("parent class it is !");
    }
}
class UsesAB{
    void display (UsesA a){
        a.show();
        System.out.println("child class it is");
    }
}
public class ClassRelationships {
    static void main(String[] args) {
        UsesAB a= new UsesAB();
        UsesA b=new UsesA();
        a.display(b);
    }
}
// is A - inheritance

