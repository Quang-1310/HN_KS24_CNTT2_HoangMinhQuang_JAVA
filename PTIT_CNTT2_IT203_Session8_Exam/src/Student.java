import java.util.Scanner;

public class Student {
    private String id;
    private String name;
    private double score;
    static int count = 0;

    public Student() {}

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getScore() {
        return score;
    }

    public String getRank() {
        if (this.score >= 8){
            return "Gioi";
        }
        else if (this.score >= 6.5){
            return "Kha";
        }
        else{
            return "Trung Binh";
        }
    }

    public static void display(Student[] arr) {
        if (count == 0) {
            System.out.println("Danh sách trống!");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.printf("MSSV: %s - Tên: %s - Điểm: %.1f - Học lực: %s\n", arr[i].getId(), arr[i].getName(), arr[i].getScore(), arr[i].getRank());
        }
    }

    public static void main(String[] args) {
        int chosse;
        Student[] arr = new Student[100];
        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("""
                    \n===== QUẢN LÝ ĐIỂM SINH VIÊN =====
                    1. Nhập danh sách sinh viên
                    2. Hiển thị danh sách sinh viên
                    3. Tìm kiếm sinh viên theo học lực
                    4. Sắp xếp theo học lực giảm dần
                    5. Thoát
                    =========================
                    Chọn chức năng: """);

            chosse = Integer.parseInt(sc.nextLine());

            switch (chosse) {
                case 1:
                    System.out.print("Mời nhập số lượng sinh viên thêm mới: ");
                    int number = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < number; i++) {
                        System.out.printf("Nhập sinh viên thứ: %d", (count + 1));
                        System.out.print("\n");
                        System.out.print("Nhập ID (SVxxx): ");
                        String studentId = sc.nextLine();
                        if (!studentId.matches("SV[0-9]{3}")) {
                            System.out.println("Mã sinh viên không hợp lệ");
                            break;
                        }

                        System.out.print("Nhập tên sinh viên: ");
                        String studentName = sc.nextLine();
                        if (studentName.isBlank()) {
                            System.out.println("Tên sinh viên không được để trống");
                            break;
                        }

                        System.out.print("Nhập điểm sinh viên: ");
                        double studentScore = Double.parseDouble(sc.nextLine());


                        arr[count] = new Student(studentId, studentName, studentScore);
                        count++;
                    }
                    break;

                case 2:
                    display(arr);
                    break;

                case 3:
                    System.out.print("Nhập học lực cần tìm (Gioi/Kha/Trung Binh): ");
                    String findRank = sc.nextLine();
                    System.out.println("Kết quả tìm kiếm:");
                    for (int i = 0; i < count; i++) {
                        if (arr[i].getRank().equalsIgnoreCase(findRank)) {
                            System.out.printf("MSSV: %s - Tên: %s - Điểm: %.1f\n", arr[i].getId(), arr[i].getName(), arr[i].getScore());
                        }
                    }
                    break;

                case 4:
                    for (int i = 0; i < count - 1; i++) {
                        for (int j = i + 1; j < count; j++) {
                            if (arr[i].getScore() < arr[j].getScore()) {
                                Student temp = arr[i];
                                arr[i] = arr[j];
                                arr[j] = temp;
                            }
                        }
                    }
                    System.out.print("Sắp xếp theo học lực giảm dần: \n");
                    display(arr);
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Chức năng không hợp lệ");
            }
        } while (chosse != 5);
    }
}