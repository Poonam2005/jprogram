class binarys
{
    void binarysearch(int n[],int key)
    {
       int start=0,end=n.length-1,mid;
       while(start<=end)
       {
        mid=(start+end)/2;
        if(n[mid]==key)
        {
            System.out.println("element found at location:"+mid);
        }
        if(n[mid]<key)
        {
            start=mid+1;
           
        }
        else{
            end =mid-1;
        }
       

       }
       
       
    }
    public static void main(String[] args) {
        int n[]={10,20,30,40,50};
        int key=60;
        binarys obj = new binarys();
        obj.binarysearch(n, key);

    }
}