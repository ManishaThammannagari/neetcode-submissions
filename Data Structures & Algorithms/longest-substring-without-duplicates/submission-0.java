class Solution {
    public int lengthOfLongestSubstring(String s) {

        int left=0;
       int right=0;
        int maxLength=0;
        Set<Character> ht=new HashSet<Character>();
        for(right=0;right<s.length();right++){
            Character ch=s.charAt(right);
            while(ht.contains(ch)){
                ht.remove(s.charAt(left));
                left++;
            }
            ht.add(s.charAt(right));
            // Calculate length inside the loop
            int currentLength = right - left + 1;

            maxLength = Math.max(maxLength, currentLength);
        }
     
        return maxLength;
        
    }
}
