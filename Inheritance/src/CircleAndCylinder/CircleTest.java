package CircleAndCylinder;

public class CircleTest {
    static void main(String[] args) {
        System.out.println("--------- KIỂM THỬ LỚP CIRCLE ---------");

        // 1. Kiểm thử Constructor không tham số
        Circle circle1 = new Circle();
        System.out.println("Hình tròn 1 (Mặc định): " + circle1);
        System.out.println("Diện tích: " + circle1.getArea());
        System.out.println("Chu vi: " + circle1.getPerimeter());

        System.out.println("---------------------------------------");

        // 2. Kiểm thử Constructor có tham số
        Circle circle2 = new Circle(3.5, "RED");
        System.out.println("Hình tròn 2 (Có tham số): " + circle2);
        System.out.println("Diện tích: " + circle2.getArea());
        System.out.println("Chu vi: " + circle2.getPerimeter());

        System.out.println("---------------------------------------");

        // 3. Kiểm thử các phương thức Setter/Getter
        circle2.setRadius(5.0);
        circle2.setColor("BLUE");
        System.out.println("Hình tròn 2 (Sau khi dùng setter): " + circle2);
        System.out.println("Bán kính lấy từ getter: " + circle2.getRadius());
        System.out.println("Màu sắc lấy từ getter: " + circle2.getColor());
    }
}
