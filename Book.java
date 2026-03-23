package kha2;

public class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public static void main(String[] args){
        Book b1 = new Book("java basics", "Nguyen Van A", 99.5);

        System.out.println("Title:" +b1.title);
        System.out.println("Author:" +b1.author);
        System.out.println("Price:" +b1.price);
    }
}
