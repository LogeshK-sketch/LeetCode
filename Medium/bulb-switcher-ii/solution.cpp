class Solution {
public:
    int flipLights(int n, int presses) {
        set<int> states;

        int m = min(n, 6);

        for(int mask = 0; mask<16; mask++){
            int count = __builtin_popcount(mask);

            if(count > presses || (presses-count) %2 != 0){
                continue;
            }

            int state = 0;
            for(int i = 0; i<m; i++){
                int bulb = 1;
                if(mask&1)
                    bulb ^= 1;
                
                if(mask&2 && (i+1)%2 == 0)
                    bulb ^= 1;
                
                if(mask&4 && (i+1)%2 != 0)
                    bulb ^= 1;

                if(mask&8 && (i+1)%3 != 0)
                    bulb ^= 1;
                
                if(bulb)
                    state |= (1<<i);
            }
            states.insert(state);
        }
        return states.size();
    }
};
