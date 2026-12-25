int reverse(int y){
    long long x = y;
    long long t = 0;

    if(x<0) x = -x;
    while(x>0){
        int rem = x%10;
        if(t > (INT_MAX-rem)/10) return 0;
        t = t*10 + rem;
        x/=10;
    }
    if(y<0) t*=-1;
    return t;
}
