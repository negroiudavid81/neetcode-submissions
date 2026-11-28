class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod = 1;
        boolean hasZero = false;
        boolean hasZero2 = false;
        for (int i : nums){
            if (i == 0){
                if (hasZero){
                    hasZero2 = true;
                }
                hasZero = true;
                
            }
            else {
            prod = prod*i;}
        }
        for(int i = 0; i < nums.length; i++){
            if (!hasZero){
            nums[i] = prod/nums[i];
            }
            else{
                if (nums[i]==0){
                    if (hasZero2){
                        nums[i] = 0;
                    }
                    else{
                        nums[i] = prod;
                    }
                }
                else {
                    nums[i] = 0;
                }
            }
        }
        return nums;
    }
}  
