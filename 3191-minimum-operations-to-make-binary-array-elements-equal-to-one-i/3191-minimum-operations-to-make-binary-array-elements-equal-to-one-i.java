class Solution {
    public int minOperations(int[] nums) {
        int i = 0, j = 2;
        int n = nums.length;
        int count = 0;
        while(j<n){

            if(nums[i] == 0){
                for(int k = i;k<=j;k++){
                    nums[k] = nums[k] == 0 ? 1:0;
                }
                count++;
            }
            i++;
            j++;
        }
        int sum = 0;
        for(int a : nums){
            sum+=a;
        }
        if(sum == n){
            return count;
        }
        return -1;
    }
}