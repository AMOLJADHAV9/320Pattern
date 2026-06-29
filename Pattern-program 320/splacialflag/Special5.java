class Special5
{
   public static void main (String args[])
    {
           int n=5;
           for(int i=1;i<=(n*2)-1;i++)
            {
                 if(i<n)
                  { 
                     for(int j=i; j>=1;j--)
                  
                        System.out.print(i);
                  }
                        
                 else
                  {
                    for(int j=i;j<=(n*2)-1;j++) //6789 but we need 4321 then use (n*2)-1),6<=9
                  
                       System.out.print((n*2)-i);
                  
                  } 
                     System.out.println();
           }
     }
}
             