import java.util.*;
//lc54
public class spiral_matrix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Integer> Li = new ArrayList<>();

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] matrix = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        int left = 0;
        int right = m-1;
        int top = 0;
        int bottom = n-1;

        while(left <= right && top <= bottom){

            for(int i=left;i<=right;i++)
                Li.add(matrix[top][i]);
            top++;

            for(int i=top;i<=bottom;i++)
                Li.add(matrix[i][right]);
            right--;

            if(top<=bottom){
                for(int i=right;i>=left;i--)
                    Li.add(matrix[bottom][i]);
                bottom--;
            }

            if(left<=right){
                for(int i=bottom;i>=top;i--)
                    Li.add(matrix[i][left]);
                left++;
            }
        }

        System.out.println(Li);
    }
}