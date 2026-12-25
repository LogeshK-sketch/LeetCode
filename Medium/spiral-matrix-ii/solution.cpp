class Solution {
public:
    vector<vector<int>> generateMatrix(int n) {
        int k = 1;
        vector<vector<int>> matrix(n, vector<int>(n));
        int left = 0;
        int top = 0;
        int bottom = n-1;
        int right = n-1;

        while(top <= bottom && left <= right){
            for(int row = left; row<=right; row++){
                matrix[top][row] = k++;
            }
            top++;

            for(int col = top; col<=bottom; col++){
                matrix[col][right] = k++;
            }
            right--;

            for(int row = right; row>=left; row--){
                matrix[bottom][row] = k++;
            }
            bottom--;

            for(int col = bottom; col>=top; col--){
                matrix[col][left] = k++;
            }
            left++;
            
        }
        return matrix;
    }
};
