public class Book {

    String title;
    String author;
    int year;
    double price;

    public Book() {
        title = "Unknown";
        author = "Unknown";
        year = 2000;
        price = 0;
    }

    public Book(String title, String author, int year, double price) {

        this.title = title;
        this.author = author;
        this.year = year;
        this.price = price;
    }

    public void displayInfo() {

        System.out.println(
                "Sách: " + title +
                        " - Tác giả: " + author +
                        " - Năm: " + year +
                        " - Giá: " + price
        );
    }
}