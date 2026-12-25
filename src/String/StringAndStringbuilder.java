package String;

public class StringAndStringbuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("hello");
        System.out.println(sb);
        System.out.println(sb.append(" world"));

        System.out.println(sb.insert(5," Bhavsar"));

        System.out.println(sb.reverse());
//        System.out.println(sb.delete(5,10));

        System.out.println(sb.replace(0,7,"shravani"));

        StringBuilder sb1 = new StringBuilder("world");
        System.out.println(sb1.capacity());

        System.out.println(sb1.charAt(0));
        sb1.setCharAt(0,'h');
        System.out.println(sb1);


    }

}
