class Publication
{
String title;
int price;
int copies;
Publication(String title,int price,int copies)
{
    this.title=title;
    this.price=price;
    this.copies=copies;
}
int saleCopy()
{
    return price*copies;
}
}
class Book extends Publication
{
    String author;
    Book(String title,int price,int copies,String author)
    {
        super(title,price,copies);
        this.author=author;
    }
    void ordercopies(int n)
    {
        this.copies=this.copies+n;
    }
}
class Magazine1 extends Publication
{
    String currentIssue;
    Magazine1(String title,int price,int copies,String currentIssue)
    {
        super(title,price,copies);
        this.currentIssue=currentIssue;
    }
    void orderQty(int a)
    {
        this.copies=this.copies+a;
    }
    void receiveIssue(String newIssue)
    {
        this.currentIssue=newIssue;
    }
    public static void main(String args[])
    {
        Magazine1 m1=new Magazine1("poonam",100,2,"feb");
        Book b1=new Book("shlok",200,3,"pawar");
       
        b1.ordercopies(3);
        m1.orderQty(4);
        m1.receiveIssue("jan");

        System.out.println("book tile:"+b1.title);
        System.out.println("book price:"+b1.price);
        System.out.println("book copies:"+b1.saleCopy());
        System.out.println("magazine tile:"+m1.title);
        System.out.println("magazine price:"+m1.price);
        System.out.println("magazine copies:"+m1.saleCopy());
        System.out.println("current issue of magazine:"+m1.currentIssue);
    }
}
