class Solution {
    public String reverseByType(String s) {
        StringBuilder s1 = new StringBuilder();
        StringBuilder s2 = new StringBuilder();

        for (char ch: s.toCharArray()){
            if (Character.isLetter(ch)){
                s1.append(ch);
            }else if(!Character.isDigit(ch)){
                s2.append(ch);
            }
        }

        s1.reverse();
        s2.reverse();

        int d1 = 0;
        int d2 = 0;
        char k[] = s.toCharArray();
        for (int i = 0; i<s.length(); i++){
            if (Character.isLetter(k[i])){
                k[i] = s1.charAt(d1);
                d1++;
            }else if(!Character.isDigit(k[i])){
                k[i] = s2.charAt(d2);
                d2++;
            }
        }

        return new String(k);
    }
}
