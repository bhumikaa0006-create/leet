int search(int* nums, int numsSize, int target) {
    int start=0,end=numsSize-1,mid,idx=-1,found=0;
    while(start<=end){
        mid=start+(end-start)/2;
        if(nums[mid]==target){
            idx=mid;
            found=1;
        return mid;
        }
        else if(nums[mid]<target)
        start=mid+1;
        else
        end=mid-1;
    }
    if(found==0)
    return -1;
    else
    return idx;
}