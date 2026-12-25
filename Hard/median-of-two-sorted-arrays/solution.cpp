class Solution {
public:
    double findMedianSortedArrays(vector<int>& nums1, vector<int>& nums2) {
        nums1.insert(nums1.end(), nums2.begin(), nums2.end());
        int len = nums1.size();

        nth_element(nums1.begin(), nums1.begin()+len/2, nums1.end());
        int m = nums1[len/2];
        if(len % 2 == 0){
            int mid = len/2;
            nth_element(nums1.begin(), nums1.begin() + mid - 1,nums1.begin() + mid);
            int n = nums1[(len/2)-1];
            return (double)(m+n)/2;
        }

        return (double)m;
    }
};
