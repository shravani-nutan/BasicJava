package Basic_programs;

import java.util.Scanner;
class UserInput{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("name");
        String name = sc.next();

        System.out.println("age");
        int age =sc.nextInt();

        System.out.println("gender");
        char gender = sc.next().charAt(0);

        System.out.println("phoneNum");
        long phoneNum = sc.nextLong();

        System.out.println(name);
        System.out.println(age);
        System.out.println(gender);
        System.out.println(phoneNum);

    }
}
class fibo{
    static int fib(int n){
        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }
        return fib(n-1)+fib(n-2);
    }
    public static void main (String[] args){
         Scanner sc = new Scanner(System.in);

         System.out.println("enter number of terms:");
         int n = sc.nextInt();

         for (int i =0;i<n;i++){
             System.out.println(fib(i)+" ");
         }
         sc.close();

    }
}
