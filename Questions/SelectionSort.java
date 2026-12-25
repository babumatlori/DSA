public class SelectionSort {
   static void selectSort(int [] arr) {
        int n = arr.length;
        for(int i = 0; i < n-1; i++){
            int minIndex = i;

            for(int j = i + 1; j < n; j++) {
                if(arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }


    public static void main(String[] args) {
        int [] arr = {12, 31, 24, 312, 45, 1000, 2343};
        selectSort(arr);

        for(int num : arr) {
            System.out.println(num);
        }
    }
}
