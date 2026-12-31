public class SmallesElement {
    static int smallestElement(int [] arr) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for(int num : arr) {
            if(arr[num] < smallest) {
                secondSmallest = smallest;
                smallest = arr[num];
            }
            else if (arr[num] > smallest && arr[num] < secondSmallest) {
                secondSmallest = arr[num];

            }
        }

        return secondSmallest;
    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,67};
        System.out.println(smallestElement(arr));

        }
}
