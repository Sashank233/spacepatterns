import java.util.*;
public class practice {
  public static void main(String[] args) {
      Scanner read = new Scanner(System.in);
      System.err.print("Enter the value of n : ");
      int n = read.nextInt();
      int mid = (n/2)+1;
      int size = n + mid - 1;
      for(int i=1;i<=n;i++)
      {
        for(int j=1;j<=n;j++)
        {
      if (i == 1 || j == 1 || i == n || j == n || (i == mid && j >= mid) || (j == mid && i >= mid) || (i == size && j >= mid) || (j == size && i >= mid))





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

