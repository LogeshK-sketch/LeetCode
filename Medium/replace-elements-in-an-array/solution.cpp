class Solution {
public:
    vector<int> arrayChange(vector<int>& nums, vector<vector<int>>& operations) {
        int n = nums.size();
        int op = operations.size();

        unordered_map<int, int> mp;
        for(int i = 0; i<n; i++){
            mp[nums[i]] = i;
        }

        for(int i = 0; i<op; i++){
            int oldval = operations[i][0];
            int newval = operations[i][1];

            int idx = mp[oldval];
            nums[idx] = newval;

            mp.erase(oldval);
            mp[newval] = idx;
        }

        return nums;
    }
};
