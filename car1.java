interface Vehicle
{
  void gearchange(int a);
  void speed(int b);
  void  breaks(int b);

}
class bicycle implements Vehicle
{
    public void gearchange(int a)
    {
        System.out.println("gear="+ a);
    }
    public void speed(int b)
    {
        System.out.println("speed="+ b);
    }
    public void breaks(int b)
    {
        System.out.println("breaks="+ b);
    }
}
class bike implements Vehicle
{
   public void gearchange(int a)
    {
        System.out.println("gear="+ a);
    }
    public void speed(int b)
    {
        System.out.println("speed="+ b);
    }
    public void breaks(int b)
    {
        System.out.println("breaks="+ b);
    }
}
class car1 implements Vehicle
{
    public void gearchange(int a)
    {
        System.out.println("gear="+ a);
    }
    public void speed(int b)
    {
        System.out.println("speed="+ b);
    }
    public void breaks(int b)
    {
        System.out.println("breaks="+ b);
    }
    public static void main(String args[])
    {
        Vehicle b1=new bike();
        b1.gearchange(2);
        b1.speed(2);
        b1.breaks(2);

        Vehicle b2=new bicycle();
        b2.gearchange(21);
        b2.speed(21);
        b2.breaks(21);

        Vehicle b3=new car1();
        b3.gearchange(22);
        b3.speed(22);
        b3.breaks(22);

    }
}