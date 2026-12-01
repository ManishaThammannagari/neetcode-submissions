class Solution {
    public int firstUniqChar(String s) {
          LinkedHashMap<Character,Integer> hm=new LinkedHashMap<>();
        for(int i=0;i<s.length();i++){
            if(!hm.containsKey(s.charAt(i))){
             hm.put(s.charAt(i),i);
            }else{
               hm.put(s.charAt(i),-1);
            }
        }
        
        for(Integer val:hm.values()){
            if(val!=-1){
                return val;
            }
        }
        return -1;
    }
}