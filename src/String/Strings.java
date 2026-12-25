package String;


public class Strings {
    public static void main(String[] args) {
        String s1 = "Shravani";
        String s2 = new String("Shravani");
        char[] ch = {'s', 'h', 'r', 'a', 'v', 'a', 'n', 'i'};
        String s3 = new String(ch);
        System.out.println(s1 + s2 + s3);

//        concatination
        String f1 = "    Shravani    ";
        String f2 = "Bhavsar";
        System.out.println(f1 + f2);
        System.out.println(f1.concat(f2));
        System.out.println(f1);

        System.out.println(f1.length());
        for (int i = 0; i < f2.length(); i++) {
            System.out.println(f2.charAt(i));
        }
        System.out.println(f2.charAt(0));
        System.out.println(f2.charAt(f2.length() - 1));

//        reversing the string
        String reversed = "";
        for (int i = f2.length() - 1; i >= 0; i--) {
            reversed = reversed + f2.charAt(i);
        }
        System.out.println(reversed);

//        without assigning the new string
        for (int i = f2.length() - 1; i >= 0; i--) {
            System.out.println(f2.charAt(i));
        }
//intern method
        String a1 = new String("Hello");
        String a2 = a1.intern();
        String a3 = "hello";
        System.out.println(a1 == a2);
        System.out.println(a2 == a3);
        String a4 = a3.concat("everyone");
        System.out.println(a4);

//
        String a5 = a3;
        a3 = a3.concat("everyone");
        System.out.println(a3);
        System.out.println(a5);

        System.out.println(a1.substring(0, 4));
        System.out.println(a1.indexOf(3));

        System.out.println(a1.replace("h", "w"));
        System.out.println(a1.replaceAll("l", "o"));

        System.out.println(f1.trim());
        System.out.println(f1.strip());

        String B1 = "\t";
        String B2 = " ";
        System.out.println(B1.isEmpty());
        System.out.println(B1.isBlank());
        System.out.println(B2.isEmpty());
        System.out.println(B2.isBlank());

        System.out.println(a3.contains("he"));

        String B3 = "HELLO";
        String B4 = "hello";
        System.out.println(B4.equals(B3));
        System.out.println(B4.equalsIgnoreCase(B3));

        System.out.println(B3.repeat(1));
        System.out.println(B3.toLowerCase());
        System.out.println(B4.toUpperCase());

        char[] w = B4.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            System.out.println(ch[i]);
        }

        String B5 = "java.python,cpp";
        String[] arr = B5.split(",");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        String b6 = String.join("-", "java", "python", "cpp");
        System.out.println(b6);


        boolean B7 = true;
        String b7 = String .valueOf(B7);
        System.out.println(b7);


        System.out.println(String.format("%b",B7));

//        checks whether String contains only digits
        String B8 = "123456";
        System.out.println(B8.matches("[0-9]+"));


        String s = "Shravani";
        System.out.println(s.matches("[a-zA-Z]+"));

        System.out.println(s.codePointAt(0));

    }
}
