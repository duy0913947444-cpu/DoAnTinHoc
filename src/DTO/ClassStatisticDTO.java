package DTO;

import java.math.BigDecimal;

public class ClassStatisticDTO {
    private String lopHocPhanID;
    private int soSinhVien;
    private int soDuDiem;
    private BigDecimal trungBinh;
    private BigDecimal caoNhat;
    private BigDecimal thapNhat;
    private int soRot;

    public ClassStatisticDTO() {
    }

    public String getLopHocPhanID() {
        return lopHocPhanID;
    }

    public void setLopHocPhanID(String lopHocPhanID) {
        this.lopHocPhanID = lopHocPhanID;
    }

    public int getSoSinhVien() {
        return soSinhVien;
    }

    public void setSoSinhVien(int soSinhVien) {
        this.soSinhVien = soSinhVien;
    }

    public int getSoDuDiem() {
        return soDuDiem;
    }

    public void setSoDuDiem(int soDuDiem) {
        this.soDuDiem = soDuDiem;
    }

    public BigDecimal getTrungBinh() {
        return trungBinh;
    }

    public void setTrungBinh(BigDecimal trungBinh) {
        this.trungBinh = trungBinh;
    }

    public BigDecimal getCaoNhat() {
        return caoNhat;
    }

    public void setCaoNhat(BigDecimal caoNhat) {
        this.caoNhat = caoNhat;
    }

    public BigDecimal getThapNhat() {
        return thapNhat;
    }

    public void setThapNhat(BigDecimal thapNhat) {
        this.thapNhat = thapNhat;
    }

    public int getSoRot() {
        return soRot;
    }

    public void setSoRot(int soRot) {
        this.soRot = soRot;
    }
}
