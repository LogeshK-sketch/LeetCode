class Solution {
    public int passwordStrength(String password) {
        int point = 0;

        HashSet<Character> ch = new HashSet<>();

        for (char i: password.toCharArray()){
            ch.add(i);
        }
        for (char i: ch){
            if (Character.isUpperCase(i)) point += 2;
            else if (Character.isLowerCase(i)) point++;
            else if (Character.isDigit(i)) point += 3;
            else point += 5;
        }

        return point;
    }
}
