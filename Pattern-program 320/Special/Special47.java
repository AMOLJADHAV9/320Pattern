/*
1 11111
2  2222
3   333
4    44
5     5
6    44
7   333
8  2222
9 11111
 */

class Special47
{
     public static void main(String args[])        
       {
             int n =5;
             for(int i=1;i<=(n*2)-1;i++)
              {
                    if(i<=n)
                     {
                          for(int j=i;j>1;j--)
                             System.out.print(" ");

                          for(int j=i;j<=n;j++)
                              
                                    System.out.print(i);
                     }	
                     else
                     {
                           for(int j=i;j<(n*2)-1;j++)
                              System.out.print(" ");

                          for(int j=i;j>=n;j--)
                               
                                   System.out.print((n*2)-i);
                     }
                     System.out.println();
             }
       }
}
