class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long start[] = new long[n];
        start[0] = nums[0];
        for(int i = 1; i < n; i++){
            start[i] = start[i-1]+nums[i];
        }
        long sum = start[n-1];
        long end[] = new long[n];
        end[n-1] = nums[n-1];
        for(int i = n-2; i >= 0; i--){
            end[i] = end[i+1]+nums[i];
        }
        long avg[] = new long[n];
        for(int i = 0; i < n ; i++){
            long leftAvg = start[i]/(i+1);
            long rightAvg = 0;
            if(i != n-1){
                rightAvg =  (sum-start[i])/(n-i-1);
            }
            avg[i] = Math.abs(leftAvg - rightAvg);
        }
        long min = avg[0];
        int ans = 0;
        for(int i = 1; i < n; i++){
            if(avg[i] < min){
                min = avg[i];
                ans = i;
            }
        }
        return ans;
    }
}