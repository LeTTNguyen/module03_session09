package exercise01;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice;
        do {
            System.out.println("*********************QUẢN LÝ SINH VIÊN********************");
            System.out.println("1. Hiển thị danh sách sinh viên");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Cập nhật thông tin sinh viên theo mã sinh viên");
            System.out.println("4. Xóa sinh viên theo mã sinh viên");
            System.out.println("5. Tìm sinh viên theo tên sinh viên");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    if (students.isEmpty()){
                        System.out.println("Danh sách sinh viên trống.");
                    }else{
                        for (Student student : students){
                            student.displayData();
                        }
                    }
                    break;
                case 2:
                    System.out.print("Nhập số sinh viên cần thêm: ");
                    int n =  Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < n; i++) {
                        System.out.println("Nhập sinh viên thứ " + (i+1));
                        Student student = new Student();
                        student.inputData(sc);
                        students.add(student);
                    }
                    break;
                case 3:
                    System.out.print("Nhập mã sinh viên cần cập nhật: ");
                    String updateId = sc.nextLine();
                    boolean found = false;

                    for (Student student : students){
                        if (student.getStudentId().equals(updateId)){
                            found = true;
                            System.out.print("Nhập thông tin mới => ");
                            student.inputData(sc);
                            break;
                        }
                    }
                    if (!found){
                        System.out.println("Mã sinh viên không tồn tại.");
                    }
                    break;
                case 4:
                    System.out.print("Nhập mã sinh viên cần xóa: ");
                    String deleteId =  sc.nextLine();
                    found = false;
                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).getStudentId().equals(deleteId)){
                            found = true;
                            students.remove(i);
                            System.out.println("Đã xóa.");
                            break;
                        }
                    }
                    if (!found){
                        System.out.println("Mã sinh viên không tồn tại.");
                    }
                    break;
                case 5:
                    System.out.print("Nhập tên sinh viên cần tìm: ");
                    String searchName =  sc.nextLine();
                    int count = 0;
                    for (Student student : students){
                        if (student.getStudentName().toLowerCase().contains(searchName.toLowerCase())){
                            student.displayData();
                            count++;
                        }
                    }
                    System.out.println("Tìm thấy " + count + " sinh viên");
                    break;
                case 6:
                    System.exit(0);
                    System.out.println("Thoát chương trình.");
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }while (choice != 6);
        sc.close();
    }
}
