class arr3
{
    public static void update(int mark[])
    {
        for(int i=0;i<mark.length;i++)
        {
            mark[i]=mark[i]+1;
        }
    }
    public static void main(String args[])
    {
        int mark[]={1,2,3};
        update(mark);
        for(int i=0;i<mark.length;i++)
        {
            System.out.println("marks="+mark[i]);
        }
        
    }
}