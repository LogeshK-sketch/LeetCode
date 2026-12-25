bool isPalindrome(int x) {
    if(x < 0) return false;
    unsigned int t = x,rev = 0;
    while(t>0){
        int rem = t%10;
        rev = rev*10 + rem;
        t /= 10;
    }
    return (rev == x);
}
