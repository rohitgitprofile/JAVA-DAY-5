import java.util.Scanner;
public class Array2d{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[][] array2d = {{1,2}, {2,4,5,5}};
        System.out.println(array2d[0][1] + ", " + array2d[1][3]);
    }
}