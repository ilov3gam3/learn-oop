package kiemTraCuoiKi;

public abstract class DanhMuc implements ITinhTien{
    private String ma;
    private String ten;
    private String nxb;
    private int namXuatBan;
    private int soTrang;
    private double giaBan;
    private int soLuong;

    public DanhMuc(String ma, String ten, String nxb, int namXuatBan, int soTrang, double giaBan, int soLuong) {
        this.ma = ma;
        this.ten = ten;
        this.nxb = nxb;
        this.namXuatBan = namXuatBan;
        this.soTrang = soTrang;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getNxb() {
        return nxb;
    }

    public void setNxb(String nxb) {
        this.nxb = nxb;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = namXuatBan;
    }

    public int getSoTrang() {
        return soTrang;
    }

    public void setSoTrang(int soTrang) {
        this.soTrang = soTrang;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    @Override
    public String toString() {
        return ma + ';' +
                ten + ';' +
                 nxb + ';' +
                 namXuatBan + ";" +
                 soTrang + ";" +
                 giaBan + ";" +
                 soLuong;
    }
}
