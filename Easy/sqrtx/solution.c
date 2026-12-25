int mySqrt(int x) {
    double n = (double)x;
    for(int i = 0;i<x;i++){
        x = (x+n/x)/2;
    }
    return x;
}
