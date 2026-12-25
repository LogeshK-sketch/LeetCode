class Solution {
    public int monotoneIncreasingDigits(int n) {
        String s = Integer.toString(n);
        int[] arr = new int[s.length()];

        for (int i = 0; i<s.length(); i++){
            arr[i] = s.charAt(i) - '0';
        }

        for (int i = arr.length-1; i>0; i--){
            if  (arr[i] < arr[i-1]) {
                arr[i-1]--;
                for (int j = i; j<arr.length; j++){
                    arr[j] = 9;
                }
            }
        }

        int num = 0;

        for (int digit : arr) {
            num = num * 10 + digit;
        }

        return num;
    }
}
