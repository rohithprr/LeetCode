class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length + nums2.length;
        int i = 0, j = 0;
        int prev = 0, curr = 0;
        for (int count = 0; count <= n / 2; count++) {
            prev = curr;
            if (i == nums1.length) {
                curr = nums2[j++];
            }
            else if (j == nums2.length) {
                curr = nums1[i++];
            }
            else if (nums1[i] < nums2[j]) {
                curr = nums1[i++];
            }
            else {
                curr = nums2[j++];
            }
        }
        if (n % 2 == 0)
            return (prev + curr) / 2.0;
        return curr;
    }
}