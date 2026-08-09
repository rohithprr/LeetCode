class Solution {
    public int firstMissingPositive(int[] nums) {
        int ans=1;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
            while(set.contains(ans))
                ans++;
        }
        return ans;
    }
}