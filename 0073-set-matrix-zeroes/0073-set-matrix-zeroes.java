class Node{
    int i;
    int j;

    Node(int i,int j){
        this.i=i;
        this.j=j;
    }
}
class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        
        ArrayList<Node> arr = new ArrayList<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==0){
                    arr.add(new Node(i,j));
                }
            }
        }
        
        for(Node ele:arr){
            int row = ele.i;
            int col = ele.j;

            for(int i=0;i<m;i++){
                matrix[row][i]=0;
            }
            for(int j=0;j<n;j++){
                matrix[j][col]=0;
            }
        }

    }
}