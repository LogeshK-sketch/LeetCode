class Solution {
public:
    int minMoves(vector<int>& nums) {
        int max = *max_element(nums.begin(), nums.end());
        int i = 0;
        int count = 0;
        while(i < nums.size()){
            if(nums[i] < max){
                nums[i]++;
                count++;
            }else {
                i++;
            }
        }
        return count;
    }
};
