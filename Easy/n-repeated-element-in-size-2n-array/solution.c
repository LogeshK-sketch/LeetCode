int repeatedNTimes(int* nums, int numsSize) {
    int n = numsSize/2;

    int arr[10000] = {0};

    for(int i = 0;i<numsSize;i++){
        arr[nums[i]]++;
    }
    for(int i = 0;i<10000;i++){
        if(arr[i] == n){
            return i;
        }
    }
    return 0;
}
