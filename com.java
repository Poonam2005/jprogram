class com
{
    int real;
    int imaginary;
    com()
    {
        this.real=4;
        this.imaginary=5;
    }
    com(int r,int i)
    {
        this.real=r;
        this.imaginary=i;
    }
    void show()
    {
        System.out.println(this.real+"+"+this.imaginary+"i");
    }

    void add(com other)
    {
        int sumreal=this.real+other.real;
        int sumimaginary=this.imaginary+other.imaginary;
        System.out.println("addition of complex no:"+sumreal +"+"+ sumimaginary+"i");
    }

    void mul(com other)
    {
        int mulreal=this.real*other.real;
        int mulimaginary=this.imaginary*other.imaginary;
        System.out.println("multi of complex no:"+mulreal +"+"+ mulimaginary+"i");
    }

    void div(com other)
    {
        int divreal=this.real/other.real;
        int divimaginary=this.imaginary/other.imaginary;
        System.out.println("div of complex no:"+divreal +"+"+ divimaginary+"i");
    }


    void sub(com other)
    {
        int subreal=this.real-other.real;
        int subimaginary=this.imaginary-other.imaginary;
        System.out.println("subtraction of complex no:"+subreal +"+"+ subimaginary+"i");

    }
    public static void main(String args[])
    {
        com c1=new com();
        com c2=new com(1,2);
        c1.show();
        c2.show();
        c1.add(c2);
        c1.sub(c2);
        c1.mul(c2);
        c1.div(c2);
    }
}