class Solution {
    public String reverseWords(String s) {
        char[] arr = s.toCharArray();

        int n = s.length();

        reverse(arr, 0, n-1);

        int start = 0;
        for (int end = 0; end<=n; end++){
            if (end == n || arr[end] == ' '){
                reverse(arr, start, end-1);
                start = end+1;
            }
        }

        int i = 0, j = 0;
        while (i < n){
            while (i < n && arr[i] == ' '){
                i++;
            }
            while (i < n && arr[i] != ' '){
                arr[j++] = arr[i++];
            }

            while (i < n && arr[i] == ' ') i++;

            if (i < n){
                arr[j++] = ' ';
            }
        }
        return new String(arr, 0, j);
    }

    public static void reverse(char[] arr, int left, int right){
        while(left < right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
