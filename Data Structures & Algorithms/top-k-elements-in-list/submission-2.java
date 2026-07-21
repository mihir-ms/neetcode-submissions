class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();

        for(int i=0; i<nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        List<Integer> l = new ArrayList<Integer>(map.values());
        l.sort(null);
        List<Integer> ans = new ArrayList<Integer>();
        for(int i=l.size()-k; i<l.size();i++) {
            Integer v = l.get(i);
            map.forEach((key,value) -> {
                if(value == v && ans.indexOf(key)==-1) ans.add(key);
            });
        }
        int[] ansArr = ans.stream()
                        .mapToInt(Integer::intValue)
                        .toArray();
        return ansArr;
        
    }
}
