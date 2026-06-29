/*
EdCbA    54321
dCbA     4321
CbA      321
bA       21
A        1
bA       21
CbA      321
dCbA     4321
EdCbA    54321
*/
class Special28
{
     public static void main(String args[])        
       {
             int n =5;
             for(int i=1;i<=(n*2)-1;i++)
              {
                    if(i<=n)
                     {
                          for(int j=n-i+1;j>=1;j--)

                       if(j%2!=0)
                              System.out.print((char)(j+64)); 
                       else
                              System.out.print((char)(j+96));
                     }
                     else
                     {
                          for(int j=i-n+1;j>=1;j--)
                       if(j%2!=0)
                               System.out.print((char)(j+64));
                        else
                               System.out.print((char)(j+96)); 
                     }
                      System.out.println();
             }
       }
}
