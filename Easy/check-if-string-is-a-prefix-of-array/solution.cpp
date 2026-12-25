class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        int n = words.size();
        
        string k = "";
        for(string t: words){
            k += t;
            if(k == s){
                return true;
            }
            if(k.length() > s.length()){
                return false;
            }
        }
        return false;
    }
};
