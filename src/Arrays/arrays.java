package Arrays;

import java.util.Scanner;
import java.util.Arrays;
class arrays{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("entr size:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("enter array elements ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);

        }
    }
}

class secondLargest{
   public static int secondLargestElement(int[] args) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
       for (int arg : args) {
           if (arg > largest) {
               secondLargest = largest;
               largest = arg;
           } else if (arg < largest && arg > secondLargest) {
               secondLargest = arg;
           }
       }
        if(secondLargest == Integer.MIN_VALUE){
            return -1;
        }
        return secondLargest;
    }

    public static void main(String[] args) {
        int[] arr = {12,25,1,10,34,1};
        int result = secondLargestElement(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println(result);
    }
}

