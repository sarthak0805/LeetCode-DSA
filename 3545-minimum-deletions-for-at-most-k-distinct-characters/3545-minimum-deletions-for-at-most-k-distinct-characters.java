class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int ks = k;
        int hash[] = new int[26];
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            int index = ch - 'a';
            hash[index]++;
        }
        Arrays.sort(hash);
        Set<Character> set = new HashSet<>();
        for(char c : s.toCharArray()){
            set.add(c);
        }
        if(set.size() <= k) return 0;
        int del = 0;
        int distinct = 0;
        for(int i = 0; i < 26; i++){
            if(hash[i] > 0) distinct++;
        }

        if(distinct <= k) return 0;

        int idx = 0;

        while(distinct > k && idx < 26){
            if(hash[idx] > 0){
                del += hash[idx];
                distinct--;
            }
            idx++;
        }
        return del;
    }
}