/*
AbCdE   12345
AbCd    1234
AbC     123
Ab      12
A       1
Ab      12
AbC     123
AbCd    1234
AbcdE   12345

*/
class Special27
{
     public static void main(String args[])        
       {
             int n =5;
             for(int i=1;i<=(n*2)-1;i++)
              {
                    if(i<=n)
                     {
                          for(int j=1;j<=n-i+1;j++)

                       if(j%2!=0)
                              System.out.print((char)(j+64)); 
                       else
                              System.out.print((char)(j+96));
                     }
                     else
                     {
                          for(int j=1;j<=i-n+1;j++)
                       if(j%2!=0)
                               System.out.print((char)(j+64));
                        else
                               System.out.print((char)(j+96)); 
                     }
                      System.out.println();
             }
       }
}
