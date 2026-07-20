class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ga = new ArrayList<List<String>>();
        Map<String, List<Integer>> map = new HashMap<String, List<Integer>>();

        for(int i=0; i<strs.length; i++) {
            String s = strs[i];
            char[] sChar = s.toCharArray();
            Arrays.sort(sChar);
            String key = new String(sChar); 
            if(map.containsKey(key)) {
                map.get(key).add(i);
            }
            else {
                map.put(key,  new ArrayList<>(List.of(i)));
            }
        }
        map.forEach((key, value) -> {
            List<String> list = new ArrayList<>();
            value.forEach(v -> {
                list.add(strs[v]);
            });
            ga.add(list);
        });
        return ga;
    }
}
