import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager(100);
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm kiếm");
            System.out.println("4. Cập nhật");
            System.out.println("5. Xóa");
            System.out.println("6. Sắp xếp");
            System.out.println("7. Thống kê");
            System.out.println("9. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Mã SV: ");
                    String id = sc.nextLine();
                    System.out.print("Họ tên: ");
                    String name = sc.nextLine();
                    System.out.print("Tuổi: ");
                    int age = Integer.parseInt(sc.nextLine());
                    System.out.print("Giới tính: ");
                    String gender = sc.nextLine();
                    System.out.print("Toán: ");
                    double m = Double.parseDouble(sc.nextLine());
                    System.out.print("Lý: ");
                    double p = Double.parseDouble(sc.nextLine());
                    System.out.print("Hóa: ");
                    double c = Double.parseDouble(sc.nextLine());

                    boolean ok = manager.addStudent(
                            new Student(id, name, age, gender, m, p, c));
                    System.out.println(ok ? "Thêm thành công" : "Thêm thất bại");
                }
                case 2 -> manager.displayAll();
                case 3 -> {
                    System.out.print("Nhập tên cần tìm: ");
                    manager.findByName(sc.nextLine());
                }
                case 4 -> {
                    System.out.print("Nhập mã SV: ");
                    String id = sc.nextLine();
                    System.out.print("Tên mới: ");
                    String name = sc.nextLine();
                    System.out.print("Tuổi mới: ");
                    int age = Integer.parseInt(sc.nextLine());
                    System.out.print("Toán: ");
                    double m = Double.parseDouble(sc.nextLine());
                    System.out.print("Lý: ");
                    double p = Double.parseDouble(sc.nextLine());
                    System.out.print("Hóa: ");
                    double c = Double.parseDouble(sc.nextLine());
                    System.out.println(manager.updateStudent(id, name, age, m, p, c)
                            ? "Cập nhật thành công" : "Không tìm thấy SV");
                }
                case 5 -> {
                    System.out.print("Nhập mã SV cần xóa: ");
                    System.out.println(manager.deleteStudent(sc.nextLine())
                            ? "Đã xóa" : "Không tìm thấy");
                }
                case 6 -> {
                    manager.sortByAverageDesc();
                    System.out.println("Đã sắp xếp theo điểm TB giảm dần");
                }
                case 7 -> manager.statistics();
            }
        } while (choice != 9);
    }
}
