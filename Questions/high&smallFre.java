import java.util.HashMap;

class highsmallFre {

    public static void main(String[] args) {
        int [] arr = {1,2,2,2,3,4,3,5,6,7,3,4,7};

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFreq = 0;
        int minfreq = arr.length + 1;
        int secondElementFreq= 0;

        int secondElement = -1;
        int maxElement = -1;
        int minElement = -1;


        for(int key : map.keySet()) {
            int freq = map.get(key);
            if(freq > maxFreq){
                maxFreq = freq;
                maxElement = key;
            }
             else if (freq > secondElementFreq) {
                secondElementFreq = freq;
                secondElement = key;
            }


            if(freq < minfreq) {
                minfreq = freq;
                minElement = key;
            }

            // if(freq < secondElementFreq && maxFreq != secondElementFreq) {
            //     secondElementFreq = freq;
            //     secondElement = key;
            // }




        }
            System.out.println("Highest Element: " + maxElement);
            System.out.println("Smallest Element: " + minElement);
            System.out.println("Second highest Element: " +secondElement);

            System.out.println("Highest Element Frequency: " + maxFreq);
            System.out.println("Smallest Element Frequency: "+ minfreq);
            System.out.println("Second smallest Freq: " + secondElementFreq);
            int sum = maxElement + secondElement;
            System.out.println("Sum of highest and secondHighest element: " + sum);
    }
}
