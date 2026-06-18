class pairarray
{
    public static void pair(int n[])
    {
        for(int i=0;i<n.length;i++)
        {
           int cur=n[i];
           for(int j=i+1;j<n.length;j++)
           {
            System.out.print("("+cur+","+n[j]+")");
           }
        System.out.println();
        }

    }
    public static void main(String args[])
    {
        int n[]={2,4,6,8,10,3,4};
        pair(n);
    }
}