import java.util.Scanner;

public class main 
{
    public static void main(String[] args)
    {
         Scanner read = new Scanner(System.in);
         System.out.print("Enter the n value : ");
         int n=read.nextInt();    
         for(int i=1;i<=n;i++)
         {
            for(int j=1;j<=6;j++)
            {
                if(j==1 || j==6)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
         }

    }
}
