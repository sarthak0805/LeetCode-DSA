class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int curr = 0;
        int farthest = 0;
        int jump = 0;
        for(int i = 0; i < n - 1; i++){
            if(i == n-1) return jump;
            farthest = Math.max(farthest,i+nums[i]);
            if(i == curr){
                jump++;
                curr = farthest;
            }
        }
        return jump;
    }
}