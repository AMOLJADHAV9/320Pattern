/*
1 ----E
2 ---dd
3 --CCC
4 -bbbb
5 AAAAA
6 -bbbb
7 --CCC
8 ---dd
9 ----E
*/
class Special39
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
                                    System.out.print((char) (n-i+1 +64));
                              else
                                    System.out.print((char) (n-i+1 +96));
                     }	
                     else
                     {
                           for(int j=i;j>n;j--)
                              System.out.print(" ");

                          for(int j=i;j<=(n*2)-1;j++)
                               if(i%2!=0)
                                   System.out.print((char)(i-n+1+64));
                               else
                                   System.out.print((char)(i-n+1+96));
                     }
                     System.out.println();
             }
       }
}
