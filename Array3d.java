import java.util.Scanner;
public class Array3d{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Making a 3d array in literal type and by user input");
        int[][][] array3d1 = {{{11,22,345},{4,5,1}}, {{3,4,5,2},{34,6,4}}};
        System.out.println(array3d1[0][0][1]);
        System.out.println(array3d1[0][1][2]);
        System.out.println(array3d1[1][0][3]);
        System.out.println(array3d1[1][1][1]);
        int[][][] array3d2 = new int[2][3][2];
        System.out.println("Enter the input in 3d array at position 0-1-0");
        array3d2[0][1][0]=sc.nextInt();
        System.out.println("Printing the input received by you at the position 0-1-0 in 3darray "+ array3d2[0][1][0]);
        System.out.println("Length of both the 3d arrays are- " + array3d1.length + ", " + array3d2.length);
    }
}