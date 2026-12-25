package Basic_programs;

import java.util.Scanner;
class swap{
    public static void main(String[] args){
        int a=10,b=20;
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println(a);
        System.out.println(b);
    }
}
class RevSt{

    public static void main(String[] args){

        String name = "shravani";
        int lengN = name.length();
        String rev="";
        for (int i = lengN-1; i>=0; i--){
            rev = rev + name.charAt(i);
        }
        System.out.println(rev);

    }
}

class revnumAndPalindrone{
      public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int rev =0,rem;
       int n = sc.nextInt();
       while(n!=0){

           rem = n%10;
           rev = rev*10+rem;
           n= n/10;
       }
       //palindrone
       if (rev == n){
           System.out.println("palindrone it is ");
       }
       System.out.println(rev);
      }
}
//Armstrong number
class ArmS{
  public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int original = a;
      int sum =0,rem;
      while(a!=0){
          rem = a%10;
          sum = sum + (rem*rem*rem);
          a= a/10;
      }
      if(sum==original){
          System.out.println("Armstrong it is !");
      }
      else System.out.println("its not Armstrong ");
  }
}
