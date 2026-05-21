public class Main {

    public static void main(String[] args) {

        // Object constructor mặc định
        Book b1 = new Book();

        // Object constructor có tham số
        Book b2 = new Book(
                "Java OOP",
                "Nguyen Van A",
                2025,
                150000
        );

        // Hiển thị thông tin
        b1.displayInfo();
        b2.displayInfo();
    }
}