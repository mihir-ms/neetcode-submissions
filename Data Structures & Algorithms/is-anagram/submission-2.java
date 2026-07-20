class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        Map<Character, Integer> map = new HashMap<Character, Integer>();
        char[] sChar = s.toCharArray();
        for(int i=0; i<sChar.length; i++) {
            map.put(sChar[i], map.getOrDefault(sChar[i], 0)+1);
        }
        char[] tChar = t.toCharArray();
        for(int i=0; i<tChar.length; i++) {
            if(map.containsKey(tChar[i]) && map.get(tChar[i]) !=0) {
                map.put(tChar[i], map.get(tChar[i])-1);
            }
            else return false;
        }
        return true;
    }
}
