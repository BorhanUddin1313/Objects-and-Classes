public class Book {
    String title;
    String Author;
    String Description;
    double price;
    int numOfPage;
    double ISBN_Num;
    boolean inStock;

    public Book(String title, String author, String description, double price, int numOfPage, double ISBN_Num, boolean inStock) {
        this.title = title;
        Author = author;
        Description = description;
        this.price = price;
        this.numOfPage = numOfPage;
        this.ISBN_Num = ISBN_Num;
        this.inStock = inStock;
    }

    public Book(String title, String author, String description) {
        this.title = title;
        this.Author = author;
        this.Description = description;
    }

    public Book(String title, String author) {
        this.title = title;
        Author = author;
    }

    public Book() {
    }


}

