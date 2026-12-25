class Solution {
public:
    int minMoves2(vector<int>& nums) {
        sort(nums.begin(), nums.end());
        int mid = nums.size()/2;
        int count = 0;

        for(int i = 0; i<mid; i++){
            count += nums[mid] - nums[i];
        }

        for(int j = mid+1; j<nums.size(); j++){
            count += nums[j] - nums[mid];
        }

        return count;
    }
};
