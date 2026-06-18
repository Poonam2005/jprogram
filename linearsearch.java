class linearsearch{
    public static int search(String num[],String key)
{   
     for(int i=0;i<num.length;i++)
{    
    if(num[i]==key)
{
   return 1;
    //System.out.println(key+"element found at location:"+num[i]);
}
}

return -1;


}
    public static void main(String args[])
    {
        String num[]={"a","b","c"};
        String key="poonam";
        int index=  search(num,key);
        if(index ==1)
        {
            System.out.println("elemnt found");
        }
        else
        {
            System.out.println("elemnt not found");
        }
    }
}