/*
1  ----1
2  ---12
3  --123
4  -1234
5  12345
6  -1234
7  --123
8  ---12
9  ----1
*/


class Special34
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

                          for(int j=1;j<=i;j++)
                              System.out.print(j);
                     }	
                     else
                     {
                           for(int j=i;j>n;j--)
                              System.out.print(" ");

                          for(int j=1;j<=(2*n)-i;j++)
                              System.out.print(j);
                     }
                     System.out.println();
             }
       }
}
