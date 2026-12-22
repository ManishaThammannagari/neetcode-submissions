class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String,List<String>> hm=new HashMap<>();
        List<List<String>> res=new ArrayList<>();
        for(int i=0;i<strs.length;i++){
        char ch[]=strs[i].toCharArray();
        Arrays.sort(ch);
        String inter=String.valueOf(ch);
        if(!hm.containsKey(inter)){
        ArrayList<String> al=new ArrayList<>();
        al.add(strs[i]);
        hm.put(inter,al);
        }else{
            List<String> al=hm.get(inter);
            al.add(strs[i]);
            hm.put(inter,al);
        }
       
    }
    for(List<String> s:hm.values()){
        res.add(s);

    }
    
       return res; 
    }
}
