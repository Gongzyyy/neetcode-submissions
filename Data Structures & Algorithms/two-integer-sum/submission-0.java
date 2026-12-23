class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i = 0; i <nums.length; i++){
            for(int q = i+1; q<nums.length; q++){
                if (target - nums[q] == nums[i]){
                    return new int[]{i,q};
                }
        
            }
        }
        return null;
    }
}
