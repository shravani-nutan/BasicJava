package Basic_programs;
import java.util.Scanner;

public class areaAndCircumferenceOfCircle {

    public static void main(String[] main){
        Scanner sc= new Scanner(System.in);
        double radius = sc.nextDouble();
        double area = Math.PI * radius * radius ;
        double circumference = 2*Math.PI*radius*radius;
        System.out.println(area +circumference);
    }
}
