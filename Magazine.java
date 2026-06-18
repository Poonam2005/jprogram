class Publication {
    String title;
    int price;
    int copies;

    
    Publication(String title, int price, int copies) {
        this.title = title;
        this.price = price;
        this.copies = copies;
    }

    
    int saleCopy() {
        return price * copies;
    }
}

class Book extends Publication {
    String author;

    
    Book(String title, int price, int copies, String author) {
        super(title, price, copies);
        this.author = author;
    }

    
    void ordercopies(int n) {
        this.copies=this.copies+n;
    }
}

class Magazine extends Publication {
    String currentIssue;

    
    Magazine(String title, int price, int copies, String currentIssue) {
        super(title, price, copies);
        this.currentIssue = currentIssue;
    }

    
    void orderQty(int quantity) {
        this.copies=this.copies+quantity;
    }

    
    void receiveIssue(String newIssue) {
        this.currentIssue = newIssue;
    }



    public static void main(String args[]) {
       
        Book book1 = new Book("Java Programming", 500, 3, "John Doe");
        Magazine mag1 = new Magazine("Tech Monthly", 100, 10, "June 2024");

     
        book1.ordercopies(3); 
        mag1.orderQty(5);     
        mag1.receiveIssue("July 2024"); 

        // Display details
        System.out.println("Title of book: " + book1.title);
        System.out.println("Price of book: " + book1.price);
        System.out.println("Total sale of book: " + book1.saleCopy());

        System.out.println("Title of magazine: " + mag1.title);
        System.out.println("Price of magazine: " + mag1.price);
        System.out.println("Total sale of magazine: " + mag1.saleCopy());
        System.out.println("Current issue of magazine: " + mag1.currentIssue);
    }
}
