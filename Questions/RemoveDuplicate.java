public class RemoveDuplicate {
    static int removeDuplicate(int [] arr) {

        int i = 0;
        for(int j = 1; j < arr.length; j++) {
            if(arr[j] != arr[i]){
                i++;
                arr[i] = arr[j];
            }
        }
        return i + 1;
    }

    public static void main(String[] args) {
        int [] arr = {1,1,2,3,4,2,3,4};
        int k = removeDuplicate(arr);
        System.out.print("Unique elements: "+ k + " ");

        for(int x = 0; x < k; x++) {
            System.out.println(arr[x] + " ");
        }
    }
}
