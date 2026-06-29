/*
1 *****
2 -****
3 --***
4 ---**
5 ----*
6 ---**
7 --***
8 -****
9 *****
*/

class Special45
{
     public static void main(String args[])        
       {
             int n =5;
             for(int i=1;i<=(n*2)-1;i++)
              {
                    if(i<=n)
                     {
                          for(int j=i;j>=1;j--)
                             System.out.print(" ");

                          for(int j=i;j<=n;j++)
                              
                                    System.out.print("*");
                     }	
                     else
                     {
                           for(int j=i;j<=(n*2)-1;j++)
                              System.out.print(" ");

                          for(int j=i;j>=n;j--)
                               
                                   System.out.print("*");
                     }
                     System.out.println();
             }
       }
}
