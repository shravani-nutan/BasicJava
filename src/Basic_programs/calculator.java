package Basic_programs;

import java.util.Scanner;
public class calculator {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n1= sc.nextInt();
    int n2= sc.nextInt();
    int res;
    String sym =sc.next();
    switch(sym){
        case "+": res = n1+n2;
            System.out.println(res);
            break;

        case "-": res = n1-n2;
            System.out.println(res);
            break;

        case "*": res = n1*n2;
            System.out.println(res);
            break;

        case "/": res = n1/n2;
            System.out.println(res);
            break;

        case "%": res = n1%n2;
            System.out.println(res);
            break;

        default:
            System.out.println("invalid symbol");


    }
}
}
