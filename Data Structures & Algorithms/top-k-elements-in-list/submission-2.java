class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        HashMap <Integer, Integer> map = new HashMap<>();
        // key= number in array value= number of occurances;
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
       
        ArrayList <Integer> sortedFrequencies = new ArrayList<>(map.keySet());
        
        sortedFrequencies.sort((a, b) -> Integer.compare(map.get(b), map.get(a)));
        
        int[] mostFrequent = new int[k];

        for(int i = 0; i < k; i++){
            mostFrequent[i] = sortedFrequencies.get(i);
            System.out.println("sorted keys: "+ mostFrequent[i]);
        }

        //System.out.print(map.values());



        return mostFrequent;

    }
}
