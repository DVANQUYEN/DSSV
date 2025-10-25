package com.example.dssv;

public class Student {
    public String hoTen;
    public String maSV;
    public double diem;

    public Student(String hoTen, String maSV, double diem) {
        this.hoTen = hoTen;
        this.maSV = maSV;
        this.diem = diem;
    }

    @Override
    public String toString() {
        return hoTen + " - " + maSV + " - " + String.format("%.2f", diem);
    }
}
