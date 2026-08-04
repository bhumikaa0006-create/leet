class Solution {
    public boolean isBoomerang(int[][] points) {
        return isSame(points)&& isCollinear(points);

    }
    public boolean isSame(int[][] points){
        if(points[0][0]==points[1][0]&&points[0][1]==points[1][1])
        return false;
        if(points[0][0]==points[2][0]&&points[0][1]==points[2][1])
        return false;
        if(points[1][0]==points[2][0]&&points[1][1]==points[2][1])
        return false;
        return true;
    }
    public boolean isCollinear(int[][] points){
        if((points[1][1]-points[0][1])*(points[2][0]-points[1][0])==(points[2][1]-points[1][1])*(points[1][0]-points[0][0]))
        return false;
        return true;
    }
}