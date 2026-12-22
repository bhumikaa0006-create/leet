/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
 void quicksort(int result[],int i,int j){
    int low=i,high=j,temp;
    int pivot=result[(low+high)/2];
    while(low<=high){
        while(result[low]<pivot)low++;
        while(result[high]>pivot)high--;
        if(low<=high){
            temp=result[low];
            result[low]=result[high];
            result[high]=temp;
            low++;
            high--;
        }
    }
    if(i<high)
    quicksort(result,i,high);
    if(low<j)
    quicksort(result,low,j);
}
int* sortArray(int* nums, int numsSize, int* returnSize) {
    int low=0,high=numsSize-1,i;
    int* result=malloc(numsSize*sizeof(int));
    for(i=0;i<numsSize;i++)
    result[i]=nums[i];
   quicksort(result,low,high);
    *returnSize=numsSize;
    return result;
}
