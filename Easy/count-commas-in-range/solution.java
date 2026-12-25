class Solution {
    public int countCommas(int n) {
        int count = 0;
        int countDigit = 0;
        for(int i = 1000; i<=n; i++){
            int j = i;
            countDigit = 0;
            while(j > 0){
                countDigit++;
                j/=10;
            }
            count += (countDigit - 1)/3;
        }
        return count;
    }
}
