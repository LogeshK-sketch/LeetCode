class Solution {
    public int maximum69Number (int num) {
        String n = Integer.toString(num);

        int[] arr = new int[n.length()];
        for (int i = 0; i<n.length(); i++){
            arr[i] = n.charAt(i)-'0';
        }

        int max = num;
        int len = n.length();
        for (int i = 0; i<len; i++){
            if (arr[i] == 6){
                arr[i] = 9;
                int t = 0;
                for (int k: arr) t = t*10+k;
                if (t > max) max = t;
                arr[i] = 6;
            }
        }

        return max;
    }
}
