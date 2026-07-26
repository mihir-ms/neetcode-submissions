class Solution {

    public String encode(List<String> strs) {
        StringBuilder str = new StringBuilder();
        strs.forEach(s -> str.append(s.length() + "#" + s));
        return str.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int dash = str.indexOf('#', i);
            int size = Integer.parseInt(str.substring(i, dash));
            res.add(str.substring(dash + 1, dash + 1 + size));
            i = dash + 1 + size;
        }
        return res;
    }
}
