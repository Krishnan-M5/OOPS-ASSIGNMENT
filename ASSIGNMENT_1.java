package oop;
class Book {
    private String title;
    private String author;
    private double price;
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public Book(Book other) {
        this.title = other.title;
        this.author = other.author;
        this.price = other.price;
    }
    public void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}
public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Java Programming", "James Gosling", 499.99);    
        Book b2 = new Book(b1);
        System.out.println("Original Book:");
        b1.display();
        System.out.println("\nDuplicate Book:");
        b2.display();
    }
}
