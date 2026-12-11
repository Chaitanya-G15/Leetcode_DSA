class Solution {
    public String reverseVowels(String s) {
        HashSet<Character> vowels = new HashSet<>(Set.of('a','e','i','o','u','A','E','I','O','U'));

        char[] arr = s.toCharArray();

        int l = s.length();
        int i=0 , j=l-1;

        while(i<j){
            while(i<j && !vowels.contains(arr[i])){
                i++;
            }

            while(i<j && !vowels.contains(arr[j])){
                j--;
            }

            if(i<j){
                swap(arr, i,j);
                i++;
                j--;
            }
        }
            return new String(arr);
    }

        private void swap(char[] arr,int i,int j){
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
}