class Solution {
    public static int passwordStrength(String password) {
    int strength = 0;

    int lowerMask = 0;
    int upperMask = 0;
    int digitMask = 0;
    int specialMask = 0;

    for (char ch : password.toCharArray()) {

        if (ch >= 'a' && ch <= 'z') {
            int bit = 1 << (ch - 'a');

            if ((lowerMask & bit) == 0) {
                strength += 1;
                lowerMask |= bit;
            }
        }

        else if (ch >= 'A' && ch <= 'Z') {
            int bit = 1 << (ch - 'A');

            if ((upperMask & bit) == 0) {
                strength += 2;
                upperMask |= bit;
            }
        }

        else if (ch >= '0' && ch <= '9') {
            int bit = 1 << (ch - '0');

            if ((digitMask & bit) == 0) {
                strength += 3;
                digitMask |= bit;
            }
        }

        else {
            int pos = "!@#$".indexOf(ch);

            if (pos != -1) {
                int bit = 1 << pos;

                if ((specialMask & bit) == 0) {
                    strength += 5;
                    specialMask |= bit;
                }
            }
        }
    }

    return strength;
}
}
