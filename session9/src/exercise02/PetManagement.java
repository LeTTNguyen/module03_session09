package exercise02;

import java.util.ArrayList;
import java.util.Scanner;

public class PetManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pet> pets = new ArrayList<Pet>();
        int choice;
        do {
            System.out.println("*********************QUẢN LÝ THÚ CƯNG********************");
            System.out.println("1. Hiển thị danh sách thú cưng");
            System.out.println("2. Thêm thú cưng");
            System.out.println("3. Gọi tiếng kêu");
            System.out.println("4. Xóa thú cưng");
            System.out.println("5. Tìm thú cưng theo tên");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    if (pets.isEmpty()){
                        System.out.println("Danh sách thú cưng trống.");
                    }else{
                        for (Pet pet : pets) {
                            pet.displayData();
                        }
                    }
                    break;
                case 2:
                    System.out.println("Chọn loại thú cưng: ");
                    System.out.println("1. Dog");
                    System.out.println("2. Cat");
                    int type =  Integer.parseInt(sc.nextLine());
                    Pet pet = null;
                    if(type == 1){
                        pet =  new Dog();
                    }else if(type == 2){
                        pet =  new Cat();
                    }
                    if (pet != null) {
                        pet.inputData(sc);
                        pets.add(pet);
                    }
                    break;
                case 3:
                    for (Pet p : pets) {
                        p.displayData();
                        p.speak();
                    }
                    break;
                case 4:
                    System.out.print("Nhập mã thú cưng cần xóa: ");
                    String deleteID =  sc.nextLine();
                    boolean found = false;

                    for (int i = 0; i < pets.size(); i++) {
                        if (pets.get(i).getPetId().toLowerCase().equals(deleteID)) {
                            pets.remove(i);
                            found = true;
                            System.out.println("Dã xóa");
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Không tìm thấy thú cưng.");
                    }
                    break;
                case 5:
                    System.out.print("Nhập tên thú cưng cần tìm: ");
                    String search = sc.nextLine();
                    int count = 0;
                    for (Pet p : pets) {
                        if(p.getPetName().toLowerCase().contains(search.toLowerCase())){
                            p.displayData();
                            count++;
                        }
                    }
                    System.out.println("Tìm thấy " + count + " thú cưng");
                    break;
                case 6:
                    System.exit(0);
                    System.out.println("Thoát chương trình.");
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }while(choice!=6);
        sc.close();
    }
}
