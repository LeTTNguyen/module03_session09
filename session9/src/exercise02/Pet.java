package exercise02;

import java.util.Scanner;

public abstract class Pet {
    private String petId;
    private String petName;
    private int age;

    public Pet() {
    }

    public Pet(String petId, String petName, int age) {
        this.petId = petId;
        this.petName = petName;
        this.age = age;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void inputData(Scanner sc){
        System.out.print("Nhập mã thú cưng (C/D + 3 số): ");
        this.petId = sc.nextLine();
        System.out.print("Nhập tên thú cưng (20-50 ký tự): ");
        this.petName = sc.nextLine();
        System.out.print("Nhập tuổi: ");
        this.age = Integer.parseInt(sc.nextLine());
    }

    public void displayData(){
        System.out.println("Mã: " + petId + " - Tên: " + petName + " - Tuổi: " + age);
    }
    public abstract void speak();
}
