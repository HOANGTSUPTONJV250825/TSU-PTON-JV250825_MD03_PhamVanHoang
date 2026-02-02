package persentation;

import business.degreesManager;
import entity.degree;

import java.util.List;
import java.util.Scanner;

public class degreesManagerment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("*************DEGREES MANAGEMENT*************");
            System.out.println("1. Danh sách các bằng cấp");
            System.out.println("2. Thêm mới một bằng cấp");
            System.out.println("3. Cập nhật bằng cấp");
            System.out.println("4. Xóa bằng cấp");
            System.out.println("5. Tìm kiếm bằng cấp theo tên");
            System.out.println("6. Thoát");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    DisplayDegreesInfor();
                    break;
                case 2:
                    AddDegreesInfor(sc);
                    break;
                case 3:
                    UpdateDegreeInfor(sc);
                    break;
                case 4:
                    DeleteDegreeInfor(sc);
                    break;
                case 5:
                    FindDegreeInforByDegreeName(sc);
                    break;
                case 6:
                    System.exit(1);
                    break;
                default:
                    System.err.println("nhap vao so nguyen duong tu 1 den 6");
            }
        }while (true);
    }

    public static void DisplayDegreesInfor(){
        List<degree> degrees = degreesManager.FindAll();
        System.out.println("thong tin bang quan ly bang cap: ");
        for (degree d:degrees){
            System.out.println("------------------------------");
            d.DisplayInfor();
            System.out.println("------------------------------");
        }
    }

    public static void AddDegreesInfor(Scanner sc){
        degree degree = new degree();
        degree.InputInfor(sc);
        if (degreesManager.AddDegrees(degree)){
            System.out.println("them moi bang cap thanh cong");
        }else {
            System.err.println("them moi that bai");
        }
    }

    public static void UpdateDegreeInfor(Scanner sc){
        System.out.println("nhap vao ma so nhan vien thong tin bang can cap nhat:");
        String inEmpID = sc.nextLine();
        List<degree> degrees = degreesManager.FindInforDegree(inEmpID);
        for (degree d:degrees){
            System.out.println("------------------------------");
            d.DisplayInfor();
            System.out.println("------------------------------");
        }
        System.out.println("nhap vao ID muon cap nhat: ");
        int cout = 0;
        int inDegreeID = Integer.parseInt(sc.nextLine());
        for (degree d:degrees){
            if (d.getDegree_id() == inDegreeID){
                d.InputInfor(sc);
                degreesManager.UpdateInfor(d);
                cout = cout + 1;
            }
        }
        if (cout == 0){
            System.err.println("cap nhat that bai");
        }else {
            System.out.println("cap nhat thanh cong");
        }

    }

    public static void DeleteDegreeInfor(Scanner sc){
        System.out.println("nhap vao ma so nhan vien thong tin bang can xoa:");
        String inEmpID = sc.nextLine();
        List<degree> degrees = degreesManager.FindInforDegree(inEmpID);
        for (degree d:degrees){
            System.out.println("------------------------------");
            d.DisplayInfor();
            System.out.println("------------------------------");
        }
        System.out.println("nhap vao ID muon xoa: ");
        int inDegreeID = Integer.parseInt(sc.nextLine());
        int cout = 0;
        for (degree d:degrees){
            if (d.getDegree_id() == inDegreeID){
                degreesManager.DeleteInfor(inDegreeID);
                cout = cout + 1;
            }
        }
        if (cout == 0){
            System.err.println("xoa that bai");
        }else {
            System.out.println("xoa thanh cong");
        }
    }

    public static void FindDegreeInforByDegreeName(Scanner sc){
        System.out.println("nhap vao ten bang cap can tim:");
        String inName = sc.nextLine();
        List<degree> degrees = degreesManager.findInforByName(inName);
        System.out.println("thong tin bang quan ly thong tin bang cap theo ten:");
        for (degree d: degrees){
            System.out.println("------------------------------");
            d.DisplayInfor();
            System.out.println("------------------------------");
        }
    }

}
