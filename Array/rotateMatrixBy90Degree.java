import java.util.Arrays;

public class rotateMatrixBy90Degree {
    public static void rotate(int matrix[][]){
        int n=matrix.length;
        for(int i=0;i<n;i++){
            //transposing the matrix
            for(int j=i+1;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        //reversing each row
        for(int i=0;i<n;i++){
            int left=0;
            int right=n-1;
            while(left<right){
                int temp=matrix[i][left];
                matrix[i][left]=matrix[i][right];
                matrix[i][right]=temp;
                left++;
                right--;
            }
        }
    }
    public static void main(String[] args) {
        int matrix[][]={{1,2,3},{4,5,6},{7,8,9}};
        System.out.println("Original Matrix:");
        for (int[] row : matrix) System.out.println(Arrays.toString(row));
        
        rotate(matrix);
        
        System.out.println("\nRotated Matrix:");
        for (int[] row : matrix) System.out.println(Arrays.toString(row));
    }
}
