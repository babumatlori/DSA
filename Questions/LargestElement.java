public class LargestElement {
    static int findLargest(int [] arr) {
        int max = arr[0];

        for(int i = 1; i < arr.length; i++) {
            if(arr[i] > max) {
                max = arr[i];

            }
        }
        return max;
    }

    public static void main(String[] args) {
        int [] arr = {2,3,2,4,5,10};
            int num =  findLargest(arr);

        System.out.print("Largest no. in the array is: "+num);
    }

}
