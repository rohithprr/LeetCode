import java.util.*;

class Solution {
    public void nextPermutation(int[] nums) {
        int pivot=0,temp,swap=101,j=0,n=nums.length-1,found=0;
        while(n>0){
            if(nums[n]>nums[n-1]){
                pivot=n-1;
                found=1;
                break;
            }
            n--;
        }
        if(found==0){
            Arrays.sort(nums);
        }else{
            for(int i=pivot+1;i<nums.length;i++){
                    if(nums[i]>nums[pivot]&&nums[i]<swap){
                        swap=nums[i];
                        j=i;
                    }
                }
                temp=nums[pivot];
                nums[pivot]=swap;
                nums[j]=temp;
                Arrays.sort(nums,pivot+1,nums.length);
        }
    }
}