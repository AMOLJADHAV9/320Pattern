/*
   1 ----1
   2 ---21
   3 --321
   4 -4321
   5 54321
   6 -4321
   7 --321
   8 ---21
   9 ----1
*/
class Special35
{
     public static void main(String args[])        
       {
             int n =5;
             for(int i=1;i<=(n*2)-1;i++)
              {
                    if(i<=n)
                     {
                          for(int j=i;j<n;j++)
                              System.out.print(" ");

                          for(int j=i;j>=1;j--)
                              System.out.print(j);
                     }	
                     else
                     {
                           for(int j=i;j>n;j--)
                              System.out.print(" ");

                          for(int j=(n*2)-i;j>=1;j--)
                              System.out.print(j);
                     }
                     System.out.println();
             }
       }
}
