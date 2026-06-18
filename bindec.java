class bindec
{
    
    void bindecno(int bino)
    {
     int pow=0;
     int decno=0;
     while(bino>0)
     {
        int lastdigit=bino%10;
        decno=decno + lastdigit * (int)Math.pow(2, pow);
        pow++;
        bino=bino/10;
     }
     System.out.println(decno);
      
    }

    public static void main(String args[])
    {
        bindec b1=new bindec();
        b1.bindecno(1111);

    }
}