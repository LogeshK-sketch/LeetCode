class Solution {
public:
    string convert(string s, int numRows) {
        if(numRows == 1 || numRows>s.length()){
            return s;
        }

        vector<vector<char>> arr(numRows);

        int row = 0;
        int direction = 1;

        for(int i = 0; i<s.length(); i++){
            arr[row].push_back(s[i]);

            if(row == 0)
                direction = 1;
            else if(row == numRows-1)
                direction = -1;
            
            row += direction;
        }

        string k = "";
        for(auto &i: arr){
            for(auto &j: i){
                k += j;
            }
        }

        return k;
    }
};
