class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();

        for(int n:nums) {
            map.put(n, map.getOrDefault(n, 0)+1);
        }

        // Keep the related entries built in the map. Don't break them to perform some action on one of the entry. 
        // Rather think how you can use both the entries together as a relationship and then action performed on one of the value can still maintains the relation.
        ArrayList<Map.Entry<Integer, Integer>> entries = new ArrayList<Map.Entry<Integer, Integer>>(map.entrySet());

        entries.sort((a,b) -> b.getValue()-a.getValue());
        
        int[] arr = new int[k];
        for(int i=0; i<k; i++) {
            arr[i] = entries.get(i).getKey();
        }
        return arr;
    }
}
