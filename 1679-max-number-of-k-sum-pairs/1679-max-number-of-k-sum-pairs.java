class Solution {
    public int maxOperations(int[] nums, int k) { 
        Map<Integer , Integer> map = new HashMap<>();
        int n = nums.length , count = 0;
        for(int i=0;i<n;i++){
            int d = k - nums[i];
            if(map.getOrDefault(d , 0) > 0){
                count++;
                map.put(d ,map.get(d) - 1);
            }else{
                map.put(nums[i] , map.getOrDefault(nums[i], 0) + 1);
            }
        }
        return count;

    }
}