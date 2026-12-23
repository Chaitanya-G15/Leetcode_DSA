class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int wsum = 0;
        int n = cardPoints.length;
        for(int r=0;r<k;r++){
            // First selected k elements from left end 
            wsum += cardPoints[r];
        }

        int max = wsum;

        for(int i=0;i<k;i++){
            // Here we need to add elements from start and end of array only
            // Not the consecutive subarray
            wsum -= cardPoints[k-i-1];
            wsum += cardPoints[n-i-1];
            max = Math.max(max , wsum);
        }
        return max;
    }
}