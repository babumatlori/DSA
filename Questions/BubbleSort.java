public class BubbleSort {
    static void bubbleSort(int [] arr) {
        int n = arr.length;
        boolean swapped = false;

        for(int i = 0; i < n - 1; i++) {
            for(int j = 0; j < n - 1 - i; j++) {
                if(arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            if(!swapped) break;
        }
    }

    public static void main(String[] args) {
        int [] arr = {9,43,54,21,65,21,65,12,12,65};
        bubbleSort(arr);
        for(int num : arr) {
        System.out.print(" " + num );
        }
    }
}
