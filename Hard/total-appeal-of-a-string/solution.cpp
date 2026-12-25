class Solution {
public:
    long long appealSum(string s) {
        int n = s.length();
        vector<int> last(26, -1);

        long long sum = 0;

        for(int i = 0; i<n; i++){
            int c = s[i]-'a';
            sum += (long long)(i-last[c])*(n-i);
            last[c] = i;
        }
        return sum;
    }
};
