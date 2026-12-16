class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int n: arr){
            if(map.containsKey(n)){
                map.put(n , map.getOrDefault(n , 0) + 1);
            }else{
                map.put(n , 1);
            }
        }

        boolean ans = new HashSet<>(map.values()).size() == map.size();

        return ans;
    }
}