import java.util.Scanner;
public class SumOfArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] array = new int[4];
        System.out.println("Enter 4 digits in array");
        for(int i=0;i<array.length;i++){
            array[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<array.length;i++){
            sum+=array[i];
        }
        System.out.println("Sum of the array is " + sum);
    }
}