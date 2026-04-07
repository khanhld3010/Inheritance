package point2DAnd3D;

import java.util.Arrays;

public class Point3DTest {
    static void main(String[] args) {
        System.out.println("--------- KIỂM THỬ LỚP POINT 3D ---------");

        // 1. Kiểm thử Constructor mặc định
        Point3D p1 = new Point3D();
        System.out.println("Điểm 3D p1 (Mặc định): " + p1);

        // 2. Kiểm thử Constructor đầy đủ tham số
        Point3D p2 = new Point3D(1.5f, 2.5f, 3.5f);
        System.out.println("Điểm 3D p2 (Đầy đủ tham số): " + p2);

        System.out.println("-----------------------------------------");

        // 3. Kiểm thử Setter/Getter (Bao gồm cả hàm kế thừa từ Point2D)
        p1.setX(10.0f); // Hàm kế thừa
        p1.setY(20.0f); // Hàm kế thừa
        p1.setZ(30.0f); // Hàm của Point3D
        System.out.println("Điểm 3D p1 (Sau khi set từng trục): " + p1);
        System.out.println("Tọa độ Z của p1: " + p1.getZ());

        System.out.println("-----------------------------------------");

        // 4. Kiểm thử setXYZ và getXYZ
        p2.setXYZ(4.0f, 5.0f, 6.0f);
        System.out.println("Điểm 3D p2 (Sau khi dùng setXYZ): " + p2);

        // Dùng Arrays.toString để in mảng float[] ra màn hình dưới dạng [x, y, z]
        float[] arr3D = p2.getXYZ();
        System.out.println("Mảng tọa độ getXYZ của p2: " + Arrays.toString(arr3D));
    }
}
