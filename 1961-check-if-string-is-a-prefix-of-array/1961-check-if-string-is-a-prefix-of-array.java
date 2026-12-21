class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        int len = 0;
        for(int i = 0; i < words.length; i++){
            int currlen = words[i].length();
            len += currlen;
            if(len > n) return false;
            sb.append(words[i]);
            if(sb.toString().equals(s)) return true;
        }
        return false;
    }
}