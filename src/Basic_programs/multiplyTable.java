package Basic_programs;

import java.util.Scanner;

public class multiplyTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("the table of :");
        int tableOf = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            int a = tableOf * i;
            System.out.println(a);
        }

        System.out.println("basic_programs.factorial of:");
        int factorialOf = sc.nextInt();
        int ans = 1;
        for (int i = 1; i <= factorialOf; i++) {
            ans = ans * i;
        }
        System.out.println(ans);

        class fib {

        }


    }

}