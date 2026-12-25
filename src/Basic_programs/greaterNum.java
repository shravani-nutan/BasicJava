package Basic_programs;

import java.util.Scanner;
class greaterTwo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a,b,c;
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        if(a>b){
            if(a>c){
            System.out.println("a is greater");}
            else System.out.println("c is greater");
        }
        else{
            System.out.println("b is greater");
        }

    }
}