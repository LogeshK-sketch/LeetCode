class Solution {
public:
    int minDeletion(string s, int k) {
        vector<int> counts(26);
        for(char c: s){
            counts[c-'a']++;
        }

        int count = 0;
        for(int i: counts){
            if(i != 0){
                count++;
            }
        }

        if(count <= k) return 0;

        sort(counts.begin(), counts.end());
        counts.erase(remove(counts.begin(), counts.end(), 0), counts.end());

        int d = 0, i = 0;

        while(count > k){
            d += counts[i];
            i++;
            count--;
        }
        return d;
    }
};
