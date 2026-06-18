abstract class Shape
{
    double a1;
    double b1;
    void data1(double a,double b)
    {
        a1 = a;
        b1 = b;
    }
    abstract void computearea();

}
class rect extends Shape
{
    void computearea()
    {
        System.out.println("area of rect is="+ (0.5 * a1 * b1));
    }

}
class dynamic extends Shape
{
    void computearea()
    {
        System.out.println("area of tri is="+ (a1 * b1));
    }

    public static void main(String args[])
    {
        Shape s;
        s=new rect();
        s.data1(10,20);
        s.computearea();
        s=new dynamic();
        s.data1(30,40);
        s.computearea();


    }

}

