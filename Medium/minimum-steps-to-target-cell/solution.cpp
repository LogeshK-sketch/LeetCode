class Solution {
public:
    int minStepsToTarget(vector<vector<int>>& grid, vector<int>& target) {

        int rows = grid.size();
        int cols = grid[0].size();

        int dr[] = {-1, 0, 1, 0};
        int dc[] = {0, 1, 0, -1};

        vector<vector<bool>> visited(rows, vector<bool>(cols, false));

        queue<array<int, 3>> q;

        for(int r = 0; r < rows; r++) {
            for(int c = 0; c < cols; c++) {

                bool canEnter = false;

                if(r == 0 && (grid[r][c] & 1)) canEnter = true;
                if(c == cols-1 && (grid[r][c] & 2)) canEnter = true;
                if(r == rows-1 && (grid[r][c] & 4)) canEnter = true;
                if(c == 0 && (grid[r][c] & 8)) canEnter = true;

                if(canEnter) {
                    visited[r][c] = true;
                    q.push({r, c, 1});
                }
            }
        }

        while(!q.empty()) {

            auto [r, c, steps] = q.front();
            q.pop();

            if(r == target[0] && c == target[1])
                return steps;

            for(int i = 0; i < 4; i++) {

                if(grid[r][c] & (1 << i)) {

                    int nr = r + dr[i];
                    int nc = c + dc[i];

                    if(nr >= 0 && nr < rows &&
                       nc >= 0 && nc < cols &&
                       !visited[nr][nc]) {

                        visited[nr][nc] = true;
                        q.push({nr, nc, steps + 1});
                    }
                }
            }
        }

        return -1;
    }
};
