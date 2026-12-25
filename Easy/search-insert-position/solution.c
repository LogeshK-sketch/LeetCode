int Binary(int *arr, int left, int right, int key){
    int mid;
    while(left <= right){
        mid = (right+left)/2;
        if(key > arr[mid]){
            left = mid + 1;
        }
        else if(key < arr[mid]){
            right = mid - 1;
        }
        else{
            return mid;
        }
    }

    return left;
}

int searchInsert(int* nums, int numsSize, int target) {
    int k = Binary(nums, 0, numsSize-1, target);

    return k;
}
