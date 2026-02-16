import java.util.Scanner;
public class TraverseArrayforeachandlength{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Making a 3d array in literal type and by user input");
        int[][][] array3d = new int[2][3][2];
        System.out.println("Enter the input in 3d array");
        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                for(int k=0;k<2;k++){
                    array3d[i][j][k]=sc.nextInt();
                }
            }
        }

        System.out.println("Traversing the 3d array using for each");
        for(int[][] i:array3d){
            for(int[] j:i){
                for(int k:j){
                    System.out.println(k);
                }
            }
        }
        System.out.println("Traversing the 3d array using length");
        for(int i=0;i<array3d.length;i++){
            for(int j=0;j<array3d[i].length;j++){
                for(int k=0;k<array3d[i][j].length;k++){
                    System.out.println("Element in 3d array at position " + i + "-" + j + "-" + k + " is: " + array3d[i][j][k]);
                }
            }
        }
    }
}