/*
EEEEE  55555
dddd   4444
CCC    333
bb     22
A      1
bb     22
CCC    333
dddd   4444
EEEEE  55555
*/
class Special26
{
     public static void main(String args[])        
       {
             int n =5;
             for(int i=1;i<=(n*2)-1;i++)
              {
                    if(i<=n)
                     {
                          for(int j=i;j<=n;j++)

                       if(i%2!=0)
                              System.out.print((char)(n-i+1+64)); 
                       else
                              System.out.print((char)(n-i+1+96));
                     }
                     else
                     {
                          for(int j=i;j>=n;j--)
                       if(i%2!=0)
                               System.out.print((char)(i-n+1+64));
                        else
                               System.out.print((char)(i-n+1+96)); 
                     }
                      System.out.println();
             }
       }
}
