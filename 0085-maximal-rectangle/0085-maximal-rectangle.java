class Solution {
    public int maximalRectangle(char[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int mat[][]=new int[m][n];
        int k=0;
        for(int j=0;j<n;j++)
        mat[k][j]=Integer.parseInt(String.valueOf(matrix[k][j]));
        for(int i=1;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]=='1')
                mat[i][j]=Integer.parseInt(String.valueOf(matrix[i][j]))+mat[i-1][j];
                else
                mat[i][j]=Integer.parseInt(String.valueOf(matrix[i][j]));
            }
        }
        int max=Integer.MIN_VALUE;
        for(int row[]: mat){
            int ar=getMaxArea(row);
            max=Math.max(max,ar);
        }
        return max;
    }
    public int getMaxArea(int arr[]){
        int n=arr.length;
        Stack<Integer> st=new Stack<>();
        int nse[]=new int[n];
        nse[n-1]=n;
        st.push(n-1);
        for(int i=n-2;i>=0;i--){
            while(st.size()>0 && arr[st.peek()]>=arr[i])
            st.pop();
            if(st.size()==0)
            nse[i]=n;
            else
            nse[i]=st.peek();
            st.push(i);
        }
        while(st.size()>0)
        st.pop();
        int pse[]=new int[n];
        pse[0]=-1;
        st.push(0);
        for(int i=1;i<n;i++){
            while(st.size()>0 && arr[st.peek()]>=arr[i])
            st.pop();
            if(st.size()==0)
            pse[i]=-1;
            else
            pse[i]=st.peek();
            st.push(i);
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int ar=arr[i]*(nse[i]-pse[i]-1);
            max=Math.max(max,ar);
        }
        return max;
    }
}