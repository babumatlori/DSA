public class InsertionSort {
    static void insertSort(int [] arr) {
        int n = arr.length;

        for(int i = 1; i <= n-1; i++) {
            int j = i;
            // int key = arr[i];
            while(j > 0 && arr[j - 1] > arr[j]){
                int temp = arr[j - 1];
                arr[j - 1] = arr[j];
                arr[j] = temp;
                j--;
            }
                // arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int [] arr = {23,1,2,43,21,43};
        insertSort(arr);
        for(int num : arr) {
            System.out.print(" " + num);
        }

    }
}
