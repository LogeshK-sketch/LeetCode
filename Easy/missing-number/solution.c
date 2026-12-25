int su(int arr[],int size){
    int sum = 0;
    for(int i = 0;i<size;i++){
        sum += arr[i];
    }
    return sum;
}

int missingNumber(int* nums, int numsSize) {
    int sum = su(nums,numsSize);

    int n = (numsSize*(numsSize+1))/2;

    return n - sum;
}
