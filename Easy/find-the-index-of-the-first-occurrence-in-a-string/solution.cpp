class Solution {
public:
    int strStr(string haystack, string needle) {
        int l1 = haystack.length();
        int l2 = needle.length();
        if(l1 > l2){
            for(int i = 0; i<l1; i++){
                if(haystack.substr(i, l2) == needle) return i;
            }
        }else if(l1 == l2){
            if(haystack == needle) return 0;
        }
        return -1;
    }
};
