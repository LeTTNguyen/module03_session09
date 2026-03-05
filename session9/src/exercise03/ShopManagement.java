package exercise03;

import com.sun.security.jgss.InquireType;

import java.util.Scanner;

public class ShopManagement {
    public static Categories[] arrCategories = new Categories[100];
    public static Product[] arrProducts = new Product[100];
    public static int indexCatalog = 0;
    public static int indexProduct = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("******************SHOP MENU*******************");
            System.out.println("1. Quản lý danh mục sản phẩm");
            System.out.println("2. Quản lý sản phẩm");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    categoriesMenu(sc);
                    break;
                case 2:
                    productMenu(sc);
                    break;
                case 3:
                    System.exit(0);
                    System.out.println("Thank You!");
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    public  static void categoriesMenu(Scanner sc){
        while(true){
            System.out.println("********************CATEGORIES MENU***********");
            System.out.println("1. Nhập danh mục");
            System.out.println("2. Hiển thị danh mục");
            System.out.println("3. Cập nhật danh mục");
            System.out.println("4. Xóa danh mục");
            System.out.println("5. Cập nhật trạng thái");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    System.out.print("Nhập số danh mục: ");
                    int n =  Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < n; i++) {
                        arrCategories[indexCatalog] = new Categories();
                        arrCategories[indexCatalog].inputData(sc,arrCategories,indexCatalog);
                        indexCatalog++;
                    }
                    break;
                case 2:
                    for (int i = 0; i < indexCatalog; i++) {
                        arrCategories[i].displayData();
                    }
                    break;
                case 3:
                    System.out.print("Nhập mã danh mục cần cập nhật: ");
                    int updateId =  Integer.parseInt(sc.nextLine());
                    int indexUpdate = -1;
                    for (int i = 0; i < indexCatalog; i++) {
                        if (arrCategories[i].getCatalogId() == updateId) {
                            indexUpdate = i;
                            break;
                        }
                    }
                    if (indexUpdate == -1) {
                        System.out.println("Không tìm thấy mã danh mục.");
                    }else{
                        System.out.print("Nhập tên danh mục mới ");
                        arrCategories[indexUpdate].setCatalogName(sc.nextLine());
                        System.out.print("Nhập mô tả mới: ");
                        arrCategories[indexUpdate].setDescriptions(sc.nextLine());
                        System.out.print("Nhập trạng thái mới (true/false):");
                        arrCategories[indexUpdate].setCatalogStatus(Boolean.parseBoolean(sc.nextLine()));
                        System.out.println("Cập nhật thành công!");
                    }
                    break;
                case 4:
                    System.out.print("Nhập mã danh mục cần xóa: ");
                    int deleteId =  Integer.parseInt(sc.nextLine());
                    int indexDelete = -1;
                    for (int i = 0; i < indexCatalog; i++) {
                        if (arrCategories[i].getCatalogId() == deleteId) {
                            indexDelete = i;
                            break;
                        }
                    }
                    if (indexDelete == -1) {
                        System.out.println("Mã danh mục không tồn tại.");
                    }else{
                        boolean hasProduct = false;
                        for (int i = 0; i < indexProduct; i++) {
                            if (arrProducts[i].getCatalogId() == deleteId) {
                                hasProduct = true;
                                break;
                            }
                        }
                        if (hasProduct) {
                            System.out.println("Danh mục đang chứa sản phẩm, không thể xóa.");
                        }else{
                            for (int i = indexDelete; i < indexCatalog; i++) {
                                arrCategories[i] = arrCategories[i+1];
                            }
                            arrCategories[indexCatalog - 1] = null;
                            indexCatalog--;
                            System.out.println("Xóa danh mục thành công.");
                        }
                    }
                    break;
                case 5:
                    System.out.print("Nhập mã danh mục cần cập nhật trạng thái: ");
                    int updateStatusId = Integer.parseInt(sc.nextLine());
                    int indexUpdateStatus = -1;
                    for (int i = 0; i < indexCatalog; i++) {
                        if (arrCategories[i].getCatalogId() == updateStatusId) {
                            indexUpdateStatus = i;
                            break;
                        }
                    }
                    if (indexUpdateStatus == -1) {
                        System.out.println("Danh mục không tồn tại.");
                    }else{
                        boolean currentStatus = arrCategories[indexUpdateStatus].isCatalogStatus();
                        arrCategories[indexUpdateStatus].setCatalogStatus(!currentStatus);
                    }
                    break;
                case 6:
                    return;
            }
        }
    }

    public static void productMenu(Scanner scanner){
        while(true){
            System.out.println("*******************PRODUCT MANAGEMENT*****************");
            System.out.println("1. Nhập sản phẩm");
            System.out.println("2. Hiển thị sản phẩm");
            System.out.println("3. Sắp xếp các sản phẩm theo giá");
            System.out.println("4. Cập nhật thông tin sản phẩm theo mã sản phẩm");
            System.out.println("5. Xóa sản phẩm theo mã sản phẩm");
            System.out.println("6. Tìm kiếm các sản phẩm theo tên sản phẩm");
            System.out.println("7. Tìm kiếm sản phẩm trong khoảng giá a – b (a,b nhập từ bàn phím)");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("Nhập số sản phẩm: ");
                    int n =  Integer.parseInt(scanner.nextLine());
                    for (int i = 0; i < n; i++) {
                        arrProducts[indexProduct] = new Product();
                        arrProducts[indexProduct].inputData(scanner,arrProducts,indexProduct,arrCategories,indexCatalog);
                        indexProduct++;
                    }
                    break;
                case 2:
                    for (int i = 0; i < indexProduct; i++) {
                        arrProducts[i].displayData();
                    }
                    break;
                case 3:
                    for (int i = 0; i < indexProduct - 1; i++) {
                        for (int j = i + 1; j < indexProduct; j++) {
                            if (arrProducts[i].getPrice() >  arrProducts[j].getPrice()) {
                                Product temp =  arrProducts[i];
                                arrProducts[i] = arrProducts[j];
                                arrProducts[j] = temp;
                            }
                        }
                    }
                    System.out.println("Sắp xếp sản phẩm theo giá thành công!");
                    break;
                case 4:
                    System.out.print("Nhập mã sản phẩm cần cập nhật: ");
                    int updateId  = Integer.parseInt(scanner.nextLine());
                    int indexUpdate = -1;
                    for (int i = 0; i < indexProduct; i++) {
                        if(arrProducts[i].getProductId().equals(updateId)){
                            indexUpdate = i;
                            break;
                        }
                    }
                    if (indexUpdate == -1) {
                        System.out.println("Mã sản phẩm không tồn tại.");
                    }else{
                        System.out.print("Nhập tên sản phẩm mới: ");
                        arrProducts[indexUpdate].setProductName(scanner.nextLine());
                        System.out.print("Nhập giá mới:");
                        arrProducts[indexUpdate].setPrice(Float.parseFloat(scanner.nextLine()));
                        System.out.print("Nhập mô tả mới: ");
                        arrProducts[indexUpdate].setDescription(scanner.nextLine());
                        System.out.println("Danh sách danh mục: ");
                        for (int i = 0; i < indexCatalog; i++) {
                            System.out.println(arrCategories[i].getCatalogId()+" - "+arrProducts[i].getProductName());
                        }
                        System.out.print("Chọn mã danh mục mới: ");
                        arrProducts[indexUpdate].setCatalogId(Integer.parseInt(scanner.nextLine()));
                        System.out.print("Trạng thái (0: Bán, 1: Hết, 2: Ngừng):");
                        arrProducts[indexUpdate].setProductStatus(Integer.parseInt(scanner.nextLine()));
                        System.out.println("Cập nhật thành công.");
                    }
                    break;
                case 5:
                    System.out.print("Nhập mã sản phẩm cần xóa: ");
                    String  deleteIdProduct =  scanner.nextLine();
                    int indexDelete = -1;
                    for (int i = 0; i < indexProduct; i++) {
                        if(arrProducts[i].getProductId().equals(deleteIdProduct)){
                            indexDelete = i;
                            break;
                        }
                    }
                    if (indexDelete == -1) {
                        System.out.println("Mã sản phẩm không tồn tại.");
                    }else{
                        for (int i = indexDelete; i < indexProduct; i++) {
                            arrProducts[i] =  arrProducts[i+1];
                        }
                        arrProducts[indexProduct - 1] = null;
                        indexProduct--;
                        System.out.println("Đã xóa sản phẩm.");
                    }
                    break;
                case 6:
                    System.out.print("Nhập tên sản phẩm cần tìm:");
                    String searchName =  scanner.nextLine().toLowerCase();
                    int count = 0;
                    for (int i = 0; i < indexProduct; i++) {
                        if (arrProducts[i].getProductName().toLowerCase().contains(searchName)){
                            arrProducts[i].displayData();
                            count++;
                        }
                    }
                    if (count == 0){
                        System.out.println("không tim thấy sản phẩm.");
                    }else{
                        System.out.println("Tìm thấy " + count + " sản phẩm.");
                    }
                    break;
                case 7:
                    System.out.print("Nhập giá a: ");
                    float a =   Float.parseFloat(scanner.nextLine());
                    System.out.print("Nhập giá b:");
                    float b =   Float.parseFloat(scanner.nextLine());

                    int countP = 0;
                    for (int i = 0; i < indexProduct; i++) {
                        if (arrProducts[i].getPrice() >= a && arrProducts[i].getPrice() <= b) {
                            arrProducts[i].displayData();
                            countP++;
                        }
                    }
                    if (countP == 0){
                        System.out.println("không tìm thấy sản phẩm  trong khoảng giá từ " + a + " đến " + b);
                    }else{
                        System.out.println("Tìm thấy " + countP + " sản phẩm");
                    }
                    break;
                case 8:
                    return;
            }
        }
    }
}
