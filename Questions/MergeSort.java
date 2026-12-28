import java.util.ArrayList;

public class MergeSort {
    static void merge(int [] arr, int low, int mid, int high) {

        ArrayList<Integer> temp = new ArrayList<>();

        int left = low;
        int right = mid + 1;

        while(left <= mid && right <= high) {
            if(arr[left] <= arr[right]) {
                temp.add(arr[left]);
                left++;
            } else{
                temp.add(arr[right]);
                right++;
            }
        }

        // adding remaining left elements
        while(left <= mid) {
            temp.add(arr[left]);
            left++;
        }

        // adding remaing right elements;
        while(right <= high) {
            temp.add(arr[right]);
            right++;
        }

        for (int i = low; i <= high; i++) {
            arr[i] = temp.get(i - low);
        }

    }

    static void mergeSort(int [] arr, int low, int high) {
        if(low >= high) return;

        int mid = (low + high) / 2;

        mergeSort(arr, low, mid);

        mergeSort(arr, mid + 1, high);

        merge(arr, low, mid, high);
    }

    public static void main(String[] args) {
        int [] arr = { 2,3,1,4,6,3,6,3,2,8};
        mergeSort(arr, 0, arr.length - 1);

        System.out.println("Sorted Array: ");

        for(int num : arr) {
            System.out.print(num + " ");
        }
    }
}
