class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap <String, List<String>> sol  = new HashMap<>();
        for(String temp :strs){
            char []x = temp.toCharArray();
            Arrays.sort(x);
            String key = new String(x);
            if(!sol.containsKey(key)){
                List<String> val =new ArrayList<>();
                val.add(temp);
                sol.put(key,val);
            }
            else{
                sol.get(key).add(temp);
            }
        }
     List<List<String>> returned = new ArrayList<>(sol.values());
     return returned;
    }
}
