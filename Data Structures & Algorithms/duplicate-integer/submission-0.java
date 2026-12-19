class Solution {
    public boolean hasDuplicate(int[] nums) {
        for(int i = 0; i<nums.length; i++){
            for(int q = i+1; q <nums.length; q++){
                if(nums[i] == nums[q]){
                    return true;
                }
            }
        }
        return false;
    }
}