/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
 void merge(int a[],int n1,int b[],int n2,int c[]){
    int i=0,j=0,k=0;
    while(i<n1 && j<n2){
        if(b[j]<=a[i])
        c[k++]=b[j++];
        else{
            c[k++]=a[i++];
            
        }
    }
    while(i<n1)
    c[k++]=a[i++];
    while(j<n2)
    c[k++]=b[j++];
}
 void mergesort(int result[],int n){
   
    if(n<=1)
    return;
    int* a=malloc(n/2*sizeof(int));
    int* b=malloc((n-n/2)*sizeof(int));
    int idx=0;
    for(int i=0;i<n/2;i++)
    a[i]=result[idx++];
    for(int i=0;i<n-n/2;i++)
    b[i]=result[idx++];
    mergesort(a,n/2);
    mergesort(b,n-n/2);
    merge(a,n/2,b,n-n/2,result);
}
int* sortArray(int* nums, int numsSize, int* returnSize) {
    int* result=malloc(numsSize*sizeof(int));
    for(int i=0;i<numsSize;i++)
    result[i]=nums[i];
    mergesort(result,numsSize);
    *returnSize=numsSize;
    return result;
}

