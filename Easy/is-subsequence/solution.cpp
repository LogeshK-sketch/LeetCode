class Solution {
public:
    bool isSubsequence(string s, string t) {
        queue<char> st;
        for(char c: s){
            st.push(c);
        }
        for(char c: t){
            if(c == st.front()){
                st.pop();
            }
        }
        if(st.empty()){
            return true;
        }
        return false;
    }
};
