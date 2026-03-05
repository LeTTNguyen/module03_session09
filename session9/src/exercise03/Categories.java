package exercise03;

import java.util.Scanner;

public class Categories implements IShop {
    private int catalogId;
    private String catalogName;
    private String descriptions;
    private boolean catalogStatus;

    public Categories() {
    }

    public Categories(int catalogId, String catalogName, String décriptions, boolean catalogStatus) {
        this.catalogId = catalogId;
        this.catalogName = catalogName;
        this.descriptions = descriptions;
        this.catalogStatus = catalogStatus;
    }

    public int getCatalogId() {
        return catalogId;
    }

    public void setCatalogId(int catalogId) {
        this.catalogId = catalogId;
    }

    public String getCatalogName() {
        return catalogName;
    }

    public void setCatalogName(String catalogName) {
        this.catalogName = catalogName;
    }

    public String getDescriptions() {
        return descriptions;
    }

    public void setDescriptions(String descriptions) {
        this.descriptions = descriptions;
    }

    public boolean isCatalogStatus() {
        return catalogStatus;
    }

    public void setCatalogStatus(boolean catalogStatus) {
        this.catalogStatus = catalogStatus;
    }
    public void inputData(Scanner sc,Categories[] arrCategories, int index){
        if (index == 0){
            this.catalogId = 1;
        }else{
            this.catalogId = arrCategories[index-1].getCatalogId() + 1;
        }
        System.out.print("Nhập tên danh mục: ");
        this.catalogName = sc.nextLine();
        System.out.print("Nhập mô tả: ");
        this.descriptions = sc.nextLine();
        System.out.print("Nhập trạng thái (true/false): ");
        this.catalogStatus = Boolean.parseBoolean(sc.nextLine());
    }

    @Override
    public void displayData() {
        System.out.println("Mã danh mục: " + catalogId);
        System.out.println("Tên danh mục: " + catalogName);
        System.out.println("Mô tả: " +  descriptions);
        System.out.println("Trạng thái: " + (catalogStatus ? "Hoạt động" : "Không hoạt động"));
        System.out.println("-------------------------------");
    }
}
