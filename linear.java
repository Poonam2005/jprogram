class linear
{
    public static void main(String args[])
    {
        String list[]={"payal","poonam","sejal"};
        String key="poon";
        int index=update(list,key);
        if(index==1)
        {
            System.out.println("Element found");
        }
        else
        {
            System.out.println("Element not found");
        }
        
    }
    public static int update(String list[],String key)
    {
        for(int i=0;i<list.length;i++)
        {
            if(list[i]==key)
            {
                return i;
            }
            
        }
        return -1;
    }

}
