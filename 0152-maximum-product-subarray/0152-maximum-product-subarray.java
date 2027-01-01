class Solution {
    public int maxProduct(int[] nums) {
        int mProduct = nums[0];
        int minProduct = nums[0];
        int result = nums[0];

        for(int i = 1;i<nums.length;i++){
            int temp = mProduct;

            mProduct = Math.max(nums[i],Math.max(mProduct*nums[i],minProduct*nums[i]));

            minProduct = Math.min(nums[i],Math.min(temp*nums[i],minProduct*nums[i]));

            result = Math.max(result,mProduct);
        }
        return result;
    }
}