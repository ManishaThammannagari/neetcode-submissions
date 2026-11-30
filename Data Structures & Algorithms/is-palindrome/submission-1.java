class Solution {
    public boolean isPalindrome(String s) {
       
       String st=s.replaceAll("[^A-Za-z0-9]","").toLowerCase();

       StringBuilder sb=new StringBuilder(st);
       String reverse=sb.reverse().toString();
       return reverse.equals(st);
        
        
    }
}
