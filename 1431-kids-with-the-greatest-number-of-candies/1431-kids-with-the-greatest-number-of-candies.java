class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0 , n = candies.length;
        List<Boolean> res = new ArrayList<>();
        for(int num : candies){
            max = Math.max(num,max);
        }

        for(int i=0;i<n;i++){
            int total = candies[i] + extraCandies;
            if(total >= max){
                res.add(true);
            }
            else{
                res.add(false);
            }
        }

        return res;
    }
}