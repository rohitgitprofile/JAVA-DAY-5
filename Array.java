import java.util.Scanner;
public class Array{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] array = new int[3];
        System.out.println("Enter the amount of your salary you got in past 3 month");
        array[0]=sc.nextInt();
        array[1]=sc.nextInt();
        array[2]=sc.nextInt();
        System.out.println("Salary you entered are- " + array[0] + ", " + array[1] + ", " + array[2]);
        String[] month = {"November", "December", "January"};
        System.out.println("Months are- " + month[0] + ", " + month[1] + ", " + month[2]);
    }
}