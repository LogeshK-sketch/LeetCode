class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 0) return "";
        String temp = strs[0];
        int r = temp.length();
        for (int i = 1; i<strs.length; i++){
            String t = strs[i];
            int j = 0;
            int r1 = 0;
            while(j < t.length() && j < temp.length()){
                if(t.charAt(j) == temp.charAt(j)){
                    r1++;
                }else{
                    break;
                }
                j++;
            }
            r = Math.min(r1,r);
        }
        return temp.substring(0,r);
    }
}
