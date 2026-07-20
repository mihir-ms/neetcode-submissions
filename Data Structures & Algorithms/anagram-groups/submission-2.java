class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ga = new ArrayList<List<String>>();
        Map<String, Integer> map = new HashMap<String, Integer>();
        
        for(int i=0; i<strs.length; i++) {
            String s = strs[i];
            char[] sChar = s.toCharArray();
            Arrays.sort(sChar);
            String key = new String(sChar); 
            if(map.containsKey(key)) {
                Integer idx = map.get(key);
                ga.get(idx).add(s);
            }
            else {
                map.put(key,  ga.size());
                List<String> l = new ArrayList<String>();
                l.add(s);
                ga.add(l);
            }
        }
        return ga;
    }
}
