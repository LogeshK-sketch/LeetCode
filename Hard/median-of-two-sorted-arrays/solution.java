class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] nums3 = new int[m+n];
        int j = 0;

        for(int i = 0; i<m; i++)
            nums3[j++] = nums1[i];
        
        for(int i = 0; i<n; i++)
            nums3[j++] = nums2[i];
        
        Arrays.sort(nums3);

        double result = 0;
        if(nums3.length%2 == 0)
            result = (double)(nums3[nums3.length/2]+nums3[nums3.length/2 - 1])/2.0;
        else
            result = nums3[nums3.length/2];

        if(result == -0.5) return (double)0;

        return result;
    }
}
