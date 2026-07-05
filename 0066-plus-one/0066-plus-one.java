class Solution {
    public int[] plusOne(int[] digits) {
        ArrayList<Integer> ar=new ArrayList<>();
        int c=1;
        for(int i=digits.length-1;i>=0;i--){
            
            if(digits[i]+c>9){
               ar.add(0);
               c=1;
            }
            else{
                ar.add(digits[i]+c);
                c=0;
            }
        }
        if(c==1)
        ar.add(1);
        int arr[]=new int[ar.size()];
        int k=0;
        for(int i=ar.size()-1;i>=0;i--){
            arr[i]=ar.get(k);
            k++;
        }
        return arr;
    }
}