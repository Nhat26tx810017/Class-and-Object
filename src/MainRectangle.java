public class MainRectangle {

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();

        Rectangle r2 = new Rectangle(5);

        Rectangle r3 = new Rectangle(4, 6);

        System.out.println("=== Rectangle 1 ===");
        System.out.println("Diện tích: " + r1.getArea());
        System.out.println("Chu vi: " + r1.getPerimeter());
        System.out.println("Hình vuông: " + r1.isSquare());

        System.out.println("\n=== Rectangle 2 ===");
        System.out.println("Diện tích: " + r2.getArea());
        System.out.println("Chu vi: " + r2.getPerimeter());
        System.out.println("Hình vuông: " + r2.isSquare());

        System.out.println("\n=== Rectangle 3 ===");
        System.out.println("Diện tích: " + r3.getArea());
        System.out.println("Chu vi: " + r3.getPerimeter());
        System.out.println("Hình vuông: " + r3.isSquare());
    }
}