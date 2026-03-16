import java.util.*;
public class six {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        System.out.print("Enter the n value: ");
        int n = read.nextInt();
      for(int i=1;i<=n;i++)
      {
        for(int j=1;j<=n;j++)
        {
            if(i==1 || j==1 || i==n || i==(n+1)/2)
            {
                System.out.print("*");
            }
            else
            {
                    if(j==n && i>(n+1)/2)
                    {
                        System.out.print("*");
                    }
                    else
                    {
                        System.out.print(" ");
                    }

            }
        }
        System.out.println();
      }
    }
}
