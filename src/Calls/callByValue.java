package Calls;


public class callByValue {
    public static void main(String[] args) {
        int x=10,y=20;
        System.out.println(x);
        System.out.println(y);
        addV(x,y);
        System.out.println(x);
        System.out.println(y);

    }
   static void addV(int x,int y){
        x=x+10;
        y=y+10;
    }
//    after function call the values of x and y also got removed so the values originally in main is got printed

}


//seems to be call by refrence but its call by value internally

class Demo2{
    public static void main(String[] args) {
        Random r1= new Random();
        System.out.println(r1.x + r1.y);
        addTen(r1);
        System.out.println(r1.x + r1.y);

    }
    static void addTen(Random r){
        r.x=r.x+10;
        r.y=r.y+10;
    }
}
class Random{
    int x;
    int y;
}