class Solution {
    public int search(int[] nums, int target) {
        int pivot=-1;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]>nums[i+1]){
                pivot=i;
                break;
            }
        }
        if(target>=nums[0]&&pivot!=-1){
            for(int i=0;i<pivot+1;i++){
                if(nums[i]==target){
                    return i;
                }
            }
        }else if(pivot==-1){
            for(int i=0;i<nums.length;i++){
                if(nums[i]==target)
                    return i;
            }
        }
        else {
            for(int i=pivot+1;i<nums.length;i++){
                if(nums[i]==target){
                    return i;
                }
            }
        }
        return -1;
    }
}