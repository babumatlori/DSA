import java.util.Scanner;

public class ArraySorted {
    public boolean checkSorted(int num) {
        int larg = 0;
        int digit =(int) (num % 10);
        if(digit > larg) {
            larg = digit;
        }
        num /=10;
        return true;
    }

    public static boolean checkSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of elements: ");
        int n = sc.nextInt();
        System.out.println("enter no.: ");
        int [] arr = new int[n];
        for(int i =0; i< n; i++) {
            arr[i] =sc.nextInt();
        }

       System.out.println(checkSorted(arr));
        sc.close();
    }
}
