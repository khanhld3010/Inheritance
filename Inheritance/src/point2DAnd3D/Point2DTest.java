package point2DAnd3D;

import java.util.Arrays;

public class Point2DTest {
    static void main(String[] args) {
        System.out.println("--------- KIỂM THỬ LỚP POINT 2D ---------");

        // 1. Kiểm thử Constructor mặc định
        Point2D p1 = new Point2D();
        System.out.println("Điểm p1 (Mặc định): " + p1);

        // 2. Kiểm thử Constructor có tham số
        Point2D p2 = new Point2D(3.5f, 5.5f);
        System.out.println("Điểm p2 (Có tham số): " + p2);

        System.out.println("-----------------------------------------");

        // 3. Kiểm thử Setter/Getter đơn lẻ
        p1.setX(10.0f);
        p1.setY(20.0f);
        System.out.println("Điểm p1 (Sau khi dùng setX, setY): " + p1);
        System.out.println("Lấy tọa độ X của p1: " + p1.getX());
        System.out.println("Lấy tọa độ Y của p1: " + p1.getY());

        System.out.println("-----------------------------------------");

        // 4. Kiểm thử setXY và getXY
        p2.setXY(7.2f, 8.4f);
        System.out.println("Điểm p2 (Sau khi dùng setXY): " + p2);

        // Dùng Arrays.toString để in mảng float[] ra màn hình dưới dạng [x, y]
        float[] arr2D = p2.getXY();
        System.out.println("Mảng tọa độ getXY của p2: " + Arrays.toString(arr2D));
    }
}
