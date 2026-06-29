/*
1   AbCdE
2    AbCd
3     AbC
4      Ab
5       A
6      Ab
7     AbC
8    AbCd
9   AbCdE
*/

class Special54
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

                          for(int j=1;j<=n-i+1;j++)
                               if(j%2!=0)
                                    System.out.print((char)(j+64));
                               else
                                    System.out.print((char)(j+96));
                     }	
                     else
                     {
                           for(int j=i;j<(n*2)-1;j++)
                              System.out.print(" ");

                          for(int j=1;j<=(i-n+1);j++)
                               if(j%2!=0)
                                   System.out.print((char)(j+64));
                                else
                                   System.out.print((char)(j+96));
                     }
                     System.out.println();
             }
       }
}
