class Solution {
    public boolean hasDuplicate(int[] nums) {
        for (int i = 0; i < nums.length; i++){
            int x = nums[i];
            for (int j = 1; j < nums.length-i; j++){
                if (nums[j+i] == x){
                    return true;
                }
            }
        }
        return false;
    }
}