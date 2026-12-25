class Solution {
public:
    long long lcm(long long x, long long y){
        return x / gcd(x,y)*y;
    }

    long long gcd(long long x, long long y){
        if(y == 0) return x;
        return gcd(y, x%y);
    }

    long long nthUglyNumber(long long n, long long a, long long b, long long c) {
        long long ab = lcm(a, b);
        long long bc = lcm(b, c);
        long long ac = lcm(a, c);
        long long abc = lcm(ab,c);

        long long left = 0, right = 2000000000LL;
        while(left < right){
            long long mid = left + (right - left)/2;
            
            long long count = mid/a + mid/b + mid/c - mid/ab - mid/ac - mid/bc + mid/abc;

            if(count >= n){
                right = mid;
            }else{
                left = mid+1;
            }
        }
        return left;
    }
};
