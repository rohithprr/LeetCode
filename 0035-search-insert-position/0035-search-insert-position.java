class Solution {
    public int searchInsert(int[] nums, int target) {
        int right=nums.length-1,ans=0;
        while(right>-1){
            if(nums[right]==target){
                ans=right;
                break;
            }else if(target>nums[right]){
                ans=right+1;
                break;
            }
            right--;
        }
        return ans;
    }
}