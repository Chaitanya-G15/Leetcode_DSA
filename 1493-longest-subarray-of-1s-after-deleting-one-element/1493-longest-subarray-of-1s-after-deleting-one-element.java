class Solution {
    public int longestSubarray(int[] nums) {
        int n  = nums.length;
        int l = 0 , zcount = 0 , max = 0;

        for(int i=0;i<n;i++){
            if(nums[i] == 0){
                zcount++;
            }

            while(zcount > 1){
                if(nums[l] == 0){
                    zcount--;
                }
                l++;
            }
            max = Math.max(max , i - l + 1 - zcount);
        }
        return max == n ? max-1:max;
    }
}