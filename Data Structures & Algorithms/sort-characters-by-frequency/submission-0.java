//import java.util.stream.Collectors;

class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> hm=new HashMap<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(!hm.containsKey(s.charAt(i))){
                hm.put(s.charAt(i),1);
            }else{
                hm.put(s.charAt(i),hm.get(s.charAt(i))+1);
            }
        }
        List<Map.Entry<Character,Integer>> sorted=hm.entrySet().stream().sorted(Map.Entry.<Character, Integer>comparingByValue().reversed()).collect(Collectors.toList());

        for(Map.Entry<Character,Integer> entry:sorted){
           //sb.append(entry.getKey());
           for(int i=0;i<entry.getValue();i++){
            sb.append(entry.getKey());
           }
        }
       
        return sb.toString();
    }
}