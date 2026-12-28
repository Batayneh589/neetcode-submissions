/*class pair(){
    public int value ;
    public int key;
}*/
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int key : nums){
            if(!freq.containsKey(key)){
                freq.put(key,1);
            }
            else{
                int y = freq.get(key);
                y++;
                freq.replace(key,y);
            }
        }
        int count = freq.size();
        int max=0;
         List<Integer> key = new ArrayList<>(freq.keySet());
        for(int i =0 ;i<count;i++){
            if(freq.get(key.get(i))>max){
                max=freq.get(key.get(i));
            }
        }
        //max++;
       
        List<List <Integer>> bucket = new ArrayList<>(max);
        for(int i =0 ;i<max; i++){
            
            bucket.add(new ArrayList<>());

        }
        for(int i =0 ;i<count;i++){
            //int temp = freq.get(nums[i]);
            bucket.get(freq.get((key.get(i)))-1).add(key.get(i));
        }
        int [] returned = new int[k];
        for(int i =max,e=0 ;e<k&&i>0;i--){
            //int index = 0;
            if(bucket.get(i-1)!=null){//&&bucket.get(i-1).get(i)!=null){
            for(int q =0 ;q<(bucket.get(i-1)).size(); q++){
                returned[e]=(bucket.get(i-1)).get(q).intValue(); 
                 e++;
            }
            }
        }
        return returned ;
    }
}
