import java.util.Scanner;

public class CountOccurrence {
    public static void countOccurrence (int [] arr) {
    int count = 0;
        for( int i = 0; i< arr.length; i++) {
            if( arr[i] == 5) {
                count ++;
            }
        }
        System.out.println(count);

}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    int [] arr = new int[n];
    for(int i =0; i< n; i++) {
        arr[i] = sc.nextInt();
    }

    countOccurrence(arr);
    sc.close();
}
}
