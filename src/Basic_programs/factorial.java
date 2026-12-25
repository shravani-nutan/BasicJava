package Basic_programs;
import java.util.Scanner;
public class factorial {
    int fact = 1;

    public static void main(String[] args) {
        int num = 5, res;
        factorial f = new factorial();
        res = f.calfact(num);
        System.out.println(res);
    }

    int calfact(int num) {
        if (num > 1) {
            fact = fact * num;
            calfact(num - 1);

        }
        return fact;
    }
}


class PrintDevisors {
    public static void main(String[] args) {

    }
}
