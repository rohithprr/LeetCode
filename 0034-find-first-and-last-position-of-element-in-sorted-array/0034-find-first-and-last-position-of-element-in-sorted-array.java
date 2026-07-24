class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left=-1,right=left;
        for(int i=0;i<nums.length;i++){
            if(target==nums[i]){
                left=i;
                break;
            }
        }
        if(left!=-1){
            right=left-1;
            while(nums.length>(right+1) && nums[right+1]==target){
                right++;
            }
            return new int[]{left,right};
        }
        return new int[]{left,left};
    }
}