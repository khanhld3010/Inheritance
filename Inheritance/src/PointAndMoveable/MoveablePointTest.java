package PointAndMoveable;

public class MoveablePointTest {
    static void main(String[] args) {
        System.out.println("--------- KIỂM THỬ LỚP MOVEABLE POINT ---------");

        // 1. Tạo một điểm có thể di chuyển, bắt đầu ở (2.0, 3.0), vận tốc (1.5, 2.0)
        MoveablePoint p1 = new MoveablePoint(2.0f, 3.0f, 1.5f, 2.0f);
        System.out.println("Trạng thái ban đầu: " + p1);

        // 2. Di chuyển điểm p1 một lần
        p1.move();
        System.out.println("Sau khi di chuyển 1 lần: " + p1);
        // Kết quả kỳ vọng: tọa độ mới sẽ là x = 3.5, y = 5.0

        System.out.println("-----------------------------------------------");

        // 3. Sự lợi hại của Method Chaining (Nhờ return this)
        // Vì hàm move() trả về chính đối tượng p1, ta có thể gọi .move() liên tiếp!
        p1.move().move().move();

        System.out.println("Sau khi di chuyển liên tiếp 3 lần nữa: " + p1);

        System.out.println("-----------------------------------------------");

        // 4. Đổi vận tốc và di chuyển tiếp
        p1.setSpeed(-1.0f, -2.0f); // Đi ngược lại
        System.out.println("Sau khi đổi vận tốc thành số âm: " + p1);
        p1.move();
        System.out.println("Di chuyển với vận tốc mới: " + p1);
    }
}
