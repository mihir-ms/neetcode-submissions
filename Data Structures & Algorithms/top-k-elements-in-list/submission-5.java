class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();

        for(int n:nums) {
            map.put(n, map.getOrDefault(n, 0)+1);
        }

        List<Integer>[] freq = new ArrayList[nums.length+1];

        for(Map.Entry<Integer, Integer> entry:map.entrySet()) {
            if(freq[entry.getValue()] == null) freq[entry.getValue()] = new ArrayList<Integer>();
            freq[entry.getValue()].add(entry.getKey());
        }

        int[] arr = new int[k];
        int n=0;

        for(int i=freq.length-1; i>=0; i--) {
            if(freq[i] != null) {
                for(int j=0; j<freq[i].size(); j++) {
                    arr[n] = freq[i].get(j);
                    n++;
                }
            }
            if(n==k) break;
        }

        return arr;

    }
}