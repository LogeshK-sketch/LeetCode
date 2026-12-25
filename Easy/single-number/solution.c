int singleNumber(int* nums, int numsSize) {
    int k = nums[0];
    for(int i = 1; i<numsSize; i++){
        k ^= nums[i];
    }

    return k;
}
