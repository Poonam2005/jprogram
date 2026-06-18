class arrre
{
    void rever(int n[])
    {
       int s=0,l=n.length-1;
       while(s<l)
       {
        int temp=n[l];
        n[l]=n[s];
        n[s]=temp;
        s++;
        l--;
       }

    }
     public static void main(String[] args) {
        int n[]={10,20,30,40,50};
        arrre a=new arrre();
        a.rever(n);
        for(int i=0;i<n.length;i++)
        {
        System.out.println(n[i]);
        }
     }
}