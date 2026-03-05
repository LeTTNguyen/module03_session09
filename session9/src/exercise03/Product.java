package exercise03;

import java.util.Scanner;

public class Product implements IShop {
    private String productId;
    private String productName;
    private float price;
    private String description;
    private int catalogId;
    private int productStatus;

    public Product() {
    }

    public Product(String productId, String productName, float price, String description, int catalogId, int productStatus) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.description = description;
        this.catalogId = catalogId;
        this.productStatus = productStatus;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCatalogId() {
        return catalogId;
    }

    public void setCatalogId(int catalogId) {
        this.catalogId = catalogId;
    }

    public int getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(int productStatus) {
        this.productStatus = productStatus;
    }
    public void inputData(Scanner scanner, Product[] arrProduct, int index, Categories[] arrCategories, int indexCatalog){
        System.out.print("Nhập mã sản phẩm: ");
        this.productId = scanner.nextLine();
        System.out.print("Nhập tên sản phẩm: ");
        this.productName = scanner.nextLine();
        System.out.print("Nhập giá: ");
        this.price = Float.parseFloat(scanner.nextLine());
        System.out.print("Nhập mô tả: ");
        this.description  =  scanner.nextLine();
        System.out.println("Danh sách danh mục: ");
        for (int i = 0; i < indexCatalog; i++) {
            System.out.println(arrCategories[i].getCatalogId() + " - " +  arrCategories[i].getCatalogName());
        }
        System.out.print("Chọn mã danh mục: ");
        this.catalogId = Integer.parseInt(scanner.nextLine());
        System.out.print("Trạng thái (0: Bán, 1: Hết, 2: Ngừng): ");
        this.productStatus = Integer.parseInt(scanner.nextLine());
    }
    @Override
    public void displayData() {
        System.out.println("Mã SP: " + productId);
        System.out.println("Tên SP: " + productName);
        System.out.println("Giá: " + price);
        System.out.println("Mô tả: " +  description);
        System.out.println("Danh mục: " +  catalogId);
        System.out.println("Trạng thái: " +   productStatus);
        System.out.println("-------------------------------");
    }
}
