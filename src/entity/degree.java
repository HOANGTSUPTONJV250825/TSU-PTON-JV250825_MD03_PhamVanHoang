package entity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class degree {
    private int degree_id;
    private String degree_name;
    private String emp_id;
    private Date degree_date;
    private String school_name;
    private int degree_year;
    private String degree_classification;

    public degree() {
    }

    public degree(int degree_id, String degree_name, String emp_id, Date degree_date, String school_name, int degree_year, String degree_classification) {
        this.degree_id = degree_id;
        this.degree_name = degree_name;
        this.emp_id = emp_id;
        this.degree_date = degree_date;
        this.school_name = school_name;
        this.degree_year = degree_year;
        this.degree_classification = degree_classification;
    }

    public int getDegree_id() {
        return degree_id;
    }

    public void setDegree_id(int degree_id) {
        this.degree_id = degree_id;
    }

    public String getDegree_name() {
        return degree_name;
    }

    public void setDegree_name(String degree_name) {
        this.degree_name = degree_name;
    }

    public String getEmp_id() {
        return emp_id;
    }

    public void setEmp_id(String emp_id) {
        this.emp_id = emp_id;
    }

    public Date getDegree_date() {
        return degree_date;
    }

    public void setDegree_date(Date degree_date) {
        this.degree_date = degree_date;
    }

    public String getSchool_name() {
        return school_name;
    }

    public void setSchool_name(String school_name) {
        this.school_name = school_name;
    }

    public int getDegree_year() {
        return degree_year;
    }

    public void setDegree_year(int degree_year) {
        this.degree_year = degree_year;
    }

    public String getDegree_classification() {
        return degree_classification;
    }

    public void setDegree_classification(String degree_classification) {
        this.degree_classification = degree_classification;
    }

    public void InputInfor(Scanner sc){
        System.out.println("nhap vao ten bang cap: ");
        this.degree_name = sc.nextLine();
        System.out.println("nhap vao ma so nhan vien:");
        this.emp_id = sc.nextLine();
        System.out.println("nhap vao ngay cap bang (dd/mm/yyyy):");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            this.degree_date = sdf.parse(sc.nextLine());
        }catch (ParseException e){
            throw new RuntimeException(e);
        }
        System.out.println("nhap vao ten truong cap bang:");
        this.school_name = sc.nextLine();
        System.out.println("nhap vao nam cap bang:");
        this.degree_year = Integer.parseInt(sc.nextLine());
        System.out.println("nhap vao sep loai bang:");
        this.degree_classification = sc.nextLine();
    }

    public void DisplayInfor(){
        System.out.println("ID bang: "+this.degree_id);
        System.out.println("Ten bang cap: "+this.degree_name);
        System.out.println("Ma nhan vien: "+this.emp_id);
        System.out.println("Ngay cap bang: "+this.degree_date);
        System.out.println("Ten truong cap bang: "+this.school_name);
        System.out.println("Nam cap bang: "+this.degree_year);
        System.out.println("Xep loai: "+this.degree_classification);
    }
}
