package Basic_programs;

public class NumPatterns1 {
    public static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

class P2 {
    public static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}

class p3 {
    public static void main(String[] args) {
        int n = 1;
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" " + n);
                n = n + 1;
            }
            System.out.println();
        }
    }
}

class p4 {
    public static void main(String[] args) {
        int n = 1;
        for (int i = 1; i <= 4; i++) {
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

class p5 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int k = i - 1; k >= 1; k--) {
                System.out.print(k);
            }
            System.out.println();
        }
    }
}

class p6 {
    static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 5; j >= i; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

class p7 {
    static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            int no = i;
            for (int j = 1; j <= i; j++) {
                System.out.print(no);
                no = no + 5 - j;
            }
            System.out.println();
        }
    }
}
class p8{
    static void main(String[] args) {
        int count =0;
        for(int i=1;i<=5;i++){
            if(i%2 != 0){
            for(int j=1;j<=3;j++){
                count=count+1;
                System.out.print(count);
            }}
            else{
                int temp=count+1;
                for(int j=count+3 ;j>=temp ;j--){
                    count = count+1;
                    System.out.print(j);
                }
            }
            System.out.println();
        }
    }
}
