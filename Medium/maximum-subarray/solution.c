int max(int a,int b){
   return (a>b)?a:b; 
}

int maxSubArray(int* nums, int numsSize) {
    int maxSum = nums[0];
    int currentSum = nums[0];
    for(int i = 1; i<numsSize; i++){
        currentSum = max(nums[i],currentSum+nums[i]);
        maxSum = max(currentSum,maxSum);
    }

    return maxSum;
}
