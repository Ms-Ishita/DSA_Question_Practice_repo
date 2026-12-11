class Solution {
    public boolean checkVowels(char ch){
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')return true;
        else return false;
    }
    public int maxVowels(String s, int k){
        int left = 0;
        int max = 0;
        int vowelCount=0;
        for(int i =0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(checkVowels(ch))vowelCount++;
            if(i-left+1 == k){
                max = Math.max(vowelCount, max);
                char outgoing = s.charAt(left);
                if(checkVowels(outgoing))vowelCount--;
                left++;
            }
        }
        return max;
        
    }
}