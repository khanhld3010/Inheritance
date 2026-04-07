package CircleAndCylinder;

public class CylinderTest {
    static void main(String[] args) {
        System.out.println("--------- KIỂM THỬ LỚP CYLINDER ---------");

        // 1. Kiểm thử Constructor không tham số
        Cylinder cylinder1 = new Cylinder();
        System.out.println("Hình trụ 1 (Mặc định): " + cylinder1);
        System.out.println("Thể tích: " + cylinder1.getVolume());

        System.out.println("-----------------------------------------");

        // 2. Kiểm thử Constructor 1 tham số (chiều cao)
        Cylinder cylinder2 = new Cylinder(10.0);
        System.out.println("Hình trụ 2 (Chỉ truyền chiều cao): " + cylinder2);
        System.out.println("Thể tích: " + cylinder2.getVolume());

        System.out.println("-----------------------------------------");

        // 3. Kiểm thử Constructor đầy đủ tham số (Của cả cha và con)
        Cylinder cylinder3 = new Cylinder(2.5, "GREEN", 5.0);
        System.out.println("Hình trụ 3 (Đầy đủ tham số): " + cylinder3);
        System.out.println("Diện tích đáy (kế thừa từ Circle): " + cylinder3.getArea());
        System.out.println("Thể tích: " + cylinder3.getVolume());

        System.out.println("-----------------------------------------");

        // 4. Kiểm thử Setter/Getter
        cylinder3.setHeight(8.0);
        cylinder3.setRadius(4.0); // Gọi setter kế thừa từ lớp cha
        System.out.println("Hình trụ 3 (Sau khi đổi kích thước): " + cylinder3);
        System.out.println("Chiều cao mới: " + cylinder3.getHeight());
        System.out.println("Thể tích mới: " + cylinder3.getVolume());
    }
}
