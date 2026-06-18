 class demo1 {
    public static void main(String[] args) 
    {
         int[] marks = {10,900,30,40,50,60};
         int max=0;
         for(int i=0;i<marks.length;i++)
         {
            if(max < marks[i])
            {
                max=marks[i];
            }
         }
         System.out.println(max);

            }
        }
     
    
