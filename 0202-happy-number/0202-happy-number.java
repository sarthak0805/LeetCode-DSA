class Solution {
    public static long happy(int n){
        long sum = 0;
        while(n > 0){
            int rem = n%10;
            sum += rem*rem;
            n/=10;
        }
        return sum;
    }
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        while(n != 1){
            if(set.contains(n)) return false;
            set.add(n);
            n = (int)happy(n);
        }
        return true;
    }
}