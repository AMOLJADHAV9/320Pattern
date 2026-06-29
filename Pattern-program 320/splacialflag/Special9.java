class Special9
{
     public static void main(String args[])
       {
             int n =5;
             for(int i=1;i<=(n*2)-1;i++)
              {
                    if(i<=n)
                     {
                        for(int j=i;j>=1;j--)
                              System.out.print(n-i+1); //for print first___5
                     }
                     else
                     {
                        for(int j=i;j<=(n*2)-1;j++)
                               System.out.print(i-n+1); //for print first __2
                     }
                      System.out.println();
             }
       }
}
       