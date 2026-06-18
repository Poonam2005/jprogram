class largest_no_array
{
    public static int getlargest(int no[])
    {
        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<no.length;i++)
        {
            if(smallest>no[i])
            {
                smallest=no[i];
            }
        }
        System.out.println("the smallest no is:"+smallest);
        for(int i=0;i<no.length;i++)
        {   
            if(largest<no[i])
            {

            
            largest=no[i];
            
            }
        }
        return largest;
    }
    public static void main(String args[])
    {
        int no[]={2,3,4,55,0};
    
        System.out.println("the largest no:"+getlargest(no));
    }

}