class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer>ne= new HashSet<>();
        for(int i : nums){
            if(ne.contains(i)){
                return true;
            }
            ne.add(i);
    }
    return false;
    }
}