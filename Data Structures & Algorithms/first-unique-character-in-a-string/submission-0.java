class Solution {
    public int firstUniqChar(String s) {
        
        LinkedHashMap<Character,List<Integer>> hm=new LinkedHashMap<>();
        for(int i=0;i<s.length();i++){
            if(!hm.containsKey(s.charAt(i))){
              List<Integer> al=new ArrayList<>();
              al.add(i);
              hm.put(s.charAt(i),al);
            }else{
                List<Integer> al1=hm.get(s.charAt(i));
                al1.add(i);
                hm.put(s.charAt(i),al1);
            }
        }
        for(List<Integer> al:hm.values()){
            if(al.size()==1){
                return al.get(0);
            }
        }
        return -1;
    }
}