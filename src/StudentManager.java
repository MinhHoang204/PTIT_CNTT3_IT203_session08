public class StudentManager {
    private Student[] students;
    private int count;

    public StudentManager(int capacity) {
        students = new Student[capacity];
        count = 0;
    }

    // ===== ADD =====
    public boolean addStudent(Student s) {
        if (count >= students.length) return false;
        if (findById(s.getId()) != -1) return false;
        students[count++] = s;
        return true;
    }

    // ===== DISPLAY =====
    public void displayAll() {
        if (count == 0) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.printf("%-8s %-20s %-5s %-6s %-6s %-10s%n",
                "Mã SV", "Họ tên", "Tuổi", "GT", "ĐTB", "Xếp loại");
        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    // ===== SEARCH =====
    public int findById(String id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(id))
                return i;
        }
        return -1;
    }

    public void findByName(String keyword) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (students[i].getName().toLowerCase().contains(keyword.toLowerCase())) {
                students[i].display();
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy sinh viên!");
    }

    // ===== UPDATE =====
    public boolean updateStudent(String id, String name, int age,
                                 double m, double p, double c) {
        int idx = findById(id);
        if (idx == -1) return false;
        students[idx].setName(name);
        students[idx].setAge(age);
        students[idx].setScores(m, p, c);
        return true;
    }

    // ===== DELETE =====
    public boolean deleteStudent(String id) {
        int idx = findById(id);
        if (idx == -1) return false;
        for (int i = idx; i < count - 1; i++) {
            students[i] = students[i + 1];
        }
        students[--count] = null;
        return true;
    }

    // ===== SORT =====
    public void sortByAverageDesc() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (students[j].getAverage() < students[j + 1].getAverage()) {
                    Student tmp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = tmp;
                }
            }
        }
    }

    public void sortByNameAZ() {
        for (int i = 0; i < count - 1; i++) {
            int min = i;
            for (int j = i + 1; j < count; j++) {
                if (students[j].getName()
                        .compareToIgnoreCase(students[min].getName()) < 0) {
                    min = j;
                }
            }
            Student tmp = students[i];
            students[i] = students[min];
            students[min] = tmp;
        }
    }

    // ===== STATISTIC =====
    public void statistics() {
        int gioi = 0, kha = 0, tb = 0, yeu = 0;
        double total = 0;

        Student max = students[0];
        Student min = students[0];

        for (int i = 0; i < count; i++) {
            total += students[i].getAverage();
            switch (students[i].getRank()) {
                case "Giỏi": gioi++; break;
                case "Khá": kha++; break;
                case "Trung bình": tb++; break;
                default: yeu++;
            }
            if (students[i].getAverage() > max.getAverage()) max = students[i];
            if (students[i].getAverage() < min.getAverage()) min = students[i];
        }

        System.out.println("Giỏi: " + gioi);
        System.out.println("Khá: " + kha);
        System.out.println("Trung bình: " + tb);
        System.out.println("Yếu: " + yeu);
        System.out.printf("Điểm TB chung: %.2f%n", total / count);
        System.out.println("SV điểm cao nhất: " + max.getName());
        System.out.println("SV điểm thấp nhất: " + min.getName());
    }
}
