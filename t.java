    import java.util.Scanner;
public class t {
    public static void main(String[] args)
    {
         Scanner read = new Scanner(System.in);
         System.out.print("Enter the n value : ");
         int n=read.nextInt();    
         for(int i=1;i<=6;i++)
         {
            for(int j=1;j<=n;j++)
            {
                if(i==1 || i==6 ||j==(n/2)+1)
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


