public class SecondLargestElement {
    static int secondElement(int [] arr) {

        int max = Integer.MIN_VALUE;
        int min = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > max) {
                min = max;
                max = arr[i];
            }
            else if (arr[i] < max && arr[i] > min) {
                min = arr[i];

            }
        }

        return min;

    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        int num = secondElement(arr);
        System.out.println(num);
    }
}

