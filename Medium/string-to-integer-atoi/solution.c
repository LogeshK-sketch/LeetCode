int myAtoi(char* s) {
    int num = 0, sign = 1, i = 0;

    while (s[i] == ' '){
        i++;
    }

    if (s[i] == '-'){
        sign = -1;
        i++;
    }
    else if(s[i] == '+'){
        i++;
    }
    while(isdigit(s[i])){
        int digit = s[i]-'0';

        if ((num>INT_MAX/10) || (num == INT_MAX/10 && digit>7)){
            return sign == 1 ? INT_MAX:INT_MIN;
        }
        num = num * 10 + (s[i]-'0');
        i++;
    }
    return num*sign;
}
