class Solution {
public:
    string replaceDigits(string s) {
        string k = "";
        vector<pair<char, int>> v;
        bool flag = 0;
        if(s.length()%2 == 1){
            s += '0';
            flag = 1;
        }
        for(int i = 0; i<s.length(); i+=2){
            v.push_back({s[i], s[i+1]-'0'});
        }

        for(auto c: v){
            k += c.first;
            k += c.first+c.second;
        }
        if(flag){
            return k.substr(0, k.length()-1);
        }else{
            return k;
        }
    }
};
