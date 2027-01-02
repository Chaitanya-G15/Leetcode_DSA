class Solution {
    public int secondHighest(String s) {
        int largest = -1 , seclargest = -1;

        for(Character c: s.toCharArray()){
            if(c >= '0' && c <= '9'){
                int digit = c - '0';
                if(digit > largest){
                    seclargest = largest;
                    largest = digit;
                }
                else if(digit < largest && digit > seclargest){
                    seclargest = digit;
                }
            }
        }
        return seclargest;
    }
}