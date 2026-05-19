package presentation;

import bussiness.AssetManager;
import model.Asset;
import model.Computer;
import model.NetworkDevice;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class main_asset {
    private static AssetManager manager = new AssetManager();
    private static Scanner sc = new Scanner(System.in);
    private static DecimalFormat df = new DecimalFormat("#,###.00 VND");

    public static void showValue(Asset a, int yearsUsed) {
        System.out.println("Mã tài sản: " + a.getAssetCode());
        System.out.println("Tên tài sản: " + a.getName());
        System.out.println("Giá mua gốc: " + df.format(a.getPurchasePrice()));
        System.out.println("Giá trị hiện tại (Khấu hao " + yearsUsed + " năm): " + df.format(a.getMarketValue(yearsUsed)));
    }

    public static void main(String[] args) {
        int mainSelection;
        do {
            System.out.println("\n========= HỆ THỐNG QUẢN LÝ TÀI SẢN =========");
            System.out.println("1. Nhập tài sản mới");
            System.out.println("2. Xuất báo cáo giá trị tài sản");
            System.out.println("3. Tìm kiếm tài sản (Nạp chồng)");
            System.out.println("4. Sửa giá mua gốc");
            System.out.println("5. Thoát");
            System.out.print("Mời chọn chức năng (1-5): ");
            mainSelection = sc.nextInt();
            sc.nextLine();

            switch (mainSelection) {
                case 1:
                    System.out.println("\n--- NHẬP TÀI SẢN MỚI ---");
                    System.out.print("Nhập mã tài sản: ");
                    int code = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nhập tên tài sản: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập giá mua gốc: ");
                    double price = sc.nextDouble();

                    System.out.print("Chọn loại tài sản (1 - Máy tính, 2 - Thiết bị mạng): ");
                    int type = sc.nextInt();
                    sc.nextLine();

                    if (type == 1) {
                        System.out.print("Nhập dung lượng RAM (GB): ");
                        int ram = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nhập loại CPU: ");
                        String cpu = sc.nextLine();
                        manager.addAsset(new Computer(ram, cpu, code, name, price));
                        System.out.println("Thêm máy tính thành công!");
                    } else if (type == 2) {
                        System.out.print("Nhập số cổng mạng (Ports): ");
                        int ports = sc.nextInt();
                        sc.nextLine();
                        manager.addAsset(new NetworkDevice(ports, code, name, price));
                        System.out.println("Thêm thiết bị mạng thành công!");
                    } else {
                        System.out.println("Loại tài sản không hợp lệ!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- XUẤT BÁO CÁO TÀI SẢN ---");
                    if (manager.getAssetList().isEmpty()) {
                        System.out.println("Hệ thống trống!");
                        break;
                    }
                    System.out.print("Nhập số năm sử dụng chung để tính khấu hao: ");
                    int years = sc.nextInt();
                    sc.nextLine();

                    System.out.println("----------------------------------------");
                    for (Asset asset : manager.getAssetList()) {
                        showValue(asset, years);
                        System.out.println("----------------------------------------");
                    }
                    break;

                case 3:
                    System.out.println("\n--- TÌM KIẾM TÀI SẢN ---");
                    System.out.println("1. Tìm theo mã tài sản (Chính xác)");
                    System.out.println("2. Tìm tài sản có giá lớn hơn một mức chỉ định");
                    System.out.print("Chọn cách tìm (1-2): ");
                    int searchType = sc.nextInt();
                    sc.nextLine();

                    if (searchType == 1) {
                        System.out.print("Nhập mã tài sản cần tìm: ");
                        int searchCode = sc.nextInt();
                        Asset foundAsset = manager.search(searchCode);
                        if (foundAsset != null) {
                            System.out.println("[Kết quả] tìm thấy:");
                            showValue(foundAsset, 0);
                        } else {
                            System.out.println("Không tìm thấy tài sản có mã: " + searchCode);
                        }
                    } else if (searchType == 2) {
                        System.out.print("Nhập hạn mức giá gốc tối thiểu: ");
                        double minPrice = sc.nextDouble();
                        sc.nextLine();
                        ArrayList<Asset> results = manager.search(minPrice);
                        if (!results.isEmpty()) {
                            System.out.println("[Kết quả] Danh sách tài sản có giá > " + df.format(minPrice) + ":");
                            for (Asset a : results) {
                                System.out.println("- Mácode: " + a.getAssetCode() + " | Tên: " + a.getName() + " | Giá: " + df.format(a.getPurchasePrice()));
                            }
                        } else {
                            System.out.println("Không có tài sản nào có giá lớn hơn mức yêu cầu.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- SỬA GIÁ MUA GỐC ---");
                    System.out.print("Nhập mã tài sản cần sửa giá: ");
                    int editCode = sc.nextInt();
                    Asset assetToEdit = manager.search(editCode);

                    if (assetToEdit != null) {
                        System.out.println("Tài sản tìm thấy: " + assetToEdit.getName() + " (Giá cũ: " + df.format(assetToEdit.getPurchasePrice()) + ")");
                        System.out.print("Nhập giá mua mới: ");
                        double newPrice = sc.nextDouble();
                        sc.nextLine();
                        assetToEdit.setPurchasePrice(newPrice);
                        System.out.println("Cập nhật giá thành công!");
                    } else {
                        System.out.println("Mã tài sản không tồn tại trong hệ thống!");
                    }
                    break;

                case 5:
                    System.out.println("Cảm ơn bạn đã sử dụng phần mềm. Thoát hệ thống!");
                    break;

                default:
                    System.out.println("Lựa chọn sai, vui lòng chọn lại từ 1 đến 5!");
            }
        } while (mainSelection != 5);
    }
}