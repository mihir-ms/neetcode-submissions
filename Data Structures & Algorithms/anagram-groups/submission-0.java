class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> group = new ArrayList<List<String>>();
        int[] track = new int[strs.length];
        for(int i=0; i<strs.length; i++) {
            if(track[i]==1) continue;
            track[i]=1;
            List<String> list = new ArrayList<>();
            char[] srcChar = strs[i].toCharArray();
            Arrays.sort(srcChar);
            list.add(strs[i]);

            for(int j=i+1; j<strs.length; j++) {
                char[] dstChar = strs[j].toCharArray();
                Arrays.sort(dstChar);
                if(Arrays.equals(srcChar,dstChar)) {
                    list.add(strs[j]);
                    track[j]=1;
                }
            }
            group.add(list);
        }

        return group;
    }
}
