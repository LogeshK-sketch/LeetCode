class Solution {
    public boolean isSubsequence(String s, String t) {

        if(s.length() == 0) return true;

        StringBuilder sb = new StringBuilder();
        for(char c:t.toCharArray()){
            sb.append(c);
        }

        boolean parity = false;
        for(char c:s.toCharArray()){
            parity = false;
            for(int i = 0; i<sb.length(); i++){
                if(c == sb.charAt(i)) {
                    parity = true;
                    sb.delete(0,i+1);
                    break;
                }
            }
            if(!parity) return false;
        }
        return true;
    }
}
