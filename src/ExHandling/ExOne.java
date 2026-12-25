//package ExHandling;
//import java.io.FileInputStream;
//
//public class ExOne {
//    public static void main(String[] args) {
//        try{
//            FileInputStream fis = new FileInputStream("d:/abc.txt");
//        }
//        catch(Exception e){
//            System.out.println(e);
//        }
//    }
//}
package ExHandling ;
import java.util.Scanner;
class main{
public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.println("enter a");
    int a = sc.nextInt();
    System.out.println("enter b");
    int b = sc.nextInt();
    try {
        int c = a / b;
        System.out.println("result"+c);
    }
    catch(ArithmeticException e){
        System.out.println("cannot devide by zero");
    }
    finally{
        System.out.println("Division Complete");
    }
}}

class Arrays{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int[] arr= new int[5];
        for(int i =0 ; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        try {
            System.out.println("enter index");
            int index = sc.nextInt();
            System.out.println(arr[index]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("invalid index");
        }
    }
}