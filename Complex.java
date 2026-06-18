class Complex
{
    int real;
    int imaginary;
   Complex()
   {
    this.real=8;
    this.imaginary=4;
   }

   Complex(int r,int i)
   {
    this.real=r;
    this.imaginary=i;
   }

   void show()
   {
    System.out.println(this.real+"+"+this.imaginary+"i");
   }

   void add(Complex other)
   {
     int areal=this.real+other.real;
    int aimaginary=this.imaginary+other.imaginary;
    System.out.println("the addition is:" + areal+"+" + aimaginary+"i");
   }
   void sub(Complex other)
   {
     int sreal=this.real-other.real;
    int simaginary=this.imaginary-other.imaginary;
    System.out.println("the sub is:" + sreal+"+" + simaginary+"i");
   }
   public static void main(String args[])
   {
    Complex c1=new Complex();
    Complex c2=new Complex(4,2);
    c1.show();
    c2.show();
    c1.add(c2);
    c1.sub(c2);
   }

}