class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int n = spells.length , m = potions.length;
        int[] pairs = new int[n];
        for(int i=0;i<n;i++){
            int l = 0 , r = potions.length-1,mid = 0;

            while(l <= r){
                mid = l + (r-l) / 2;
                if(((long) potions[mid]*spells[i] )>= success){
                    r = mid -1;
                }
                else l = mid + 1;
            }

            pairs[i] = m - l;
        }
        return pairs;
    }
}