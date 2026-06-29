/*
1----A
2---bb
3--CCC
4-dddd
5EEEEE
6-dddd
7--CCC
8---bb
9----A
*/
class Special38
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
                              if(i%2!=0)
                                    System.out.print((char)(i+64));
                              else
                                    System.out.print((char)(i+96));
                     }	
                     else
                     {
                           for(int j=i;j>n;j--)
                              System.out.print(" ");

                          for(int j=i;j<=(n*2)-1;j++)
                               if(i%2!=0)
                                   System.out.print((char)((n*2)-i+64));
                               else
                                   System.out.print((char)((n*2)-i+96));
                     }
                     System.out.println();
             }
       }
}
