import java.util.HashMap;

class highsmallFre {

    public static void main(String[] args) {
        int [] arr = {1,2,2,2,3,4,3,5,6,7,3,4,7};

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for(int key : map.keySet()) {
            System.out.println(key + "--->" + map.get(key));
        }
    }
}
