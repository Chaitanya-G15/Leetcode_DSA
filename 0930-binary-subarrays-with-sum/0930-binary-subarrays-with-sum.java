class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int count = 0 , sum = 0;

        int[] prefix = new int[nums.length+1];
        prefix[0] = 1;

        for(int num : nums){
            sum += num;
            if(sum >= goal){
                count += prefix[sum-goal];
            }
            prefix[sum]++;
        }
        return count;
    }
}