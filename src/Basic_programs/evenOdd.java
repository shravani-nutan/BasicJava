package Basic_programs;

import java.util.Scanner;

class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
        number = sc.nextInt();
        if (number % 2 != 0) {
            System.out.println("odd");
        } else {
            System.out.println("even");
        }
        if (number % 4 == 0) {
            System.out.println("leap year");
        }


    }
}

class isPrime {
    public static void main(String[] args) {
        Scanner sc2 = new Scanner(System.in);
        System.out.println("Enternum :");
        int num = sc2.nextInt();
        if (num < 2) {
            System.out.println("not prime");
            return;
        }
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                System.out.println("not prime ");
                return;
            }

        }
        System.out.println("prime it is");
    }
}

class IsvowelOrConsonent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            System.out.println("entered char is vowel");
        } else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            System.out.println("consonent");
        } else {
            System.out.println("not an alphabet");
        }
    }
}
