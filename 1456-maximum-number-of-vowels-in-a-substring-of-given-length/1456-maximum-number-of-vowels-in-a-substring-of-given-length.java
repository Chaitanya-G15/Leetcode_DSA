class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        Set<Character> vowels = new HashSet<>(Set.of('a', 'e', 'i', 'o','u'));
        int count = 0;
        //First Window vowel count
        for(int i=0;i<k;i++){
            if(vowels.contains(s.charAt(i))){
                count++;
            }
        }
        int max = count;

        //Slide the window
        for(int i = k; i < n; i++) {
            if(vowels.contains(s.charAt(i-k))){
                count--;
            }
            if(vowels.contains(s.charAt(i))){
                count++;
            }
            max = Math.max(max , count);
        }
        return max;
    }
}