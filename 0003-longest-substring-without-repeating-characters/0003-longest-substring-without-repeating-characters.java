class Solution {
    public int lengthOfLongestSubstring(String s) {
       int left = 0;
       int maxLen = 0;
       HashMap<Character, Integer> map = new HashMap<>();
       for(int i =0; i<s.length(); i++){
        char ch = s.charAt(i);
        if(!map.containsKey(ch))map.put(ch, i);
        else {
            if(map.get(ch)<left);
            else left =  map.get(ch)+1;
            map.put(ch, i);
        }
        maxLen = Math.max(i-left+1,maxLen);
       } 
       return maxLen;
        
    }
}