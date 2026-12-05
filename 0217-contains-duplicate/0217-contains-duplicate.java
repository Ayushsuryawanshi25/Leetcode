class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer,Integer> dup= new HashMap<>();
        for(int x: nums){
            dup.put(x,dup.getOrDefault(x,0)+1);
            if(dup.get(x)>1){
                return true;
            }
        }
        return false;
    }
}