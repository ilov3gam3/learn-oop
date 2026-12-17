package kiemTraCuoiKi;

public class TieuThuyet extends DanhMuc{ // 1
    private String theLoai;

    public TieuThuyet(String ma, String ten, String nxb, int namXuatBan, int soTrang, double giaBan, int soLuong, String theLoai) {
        super(ma, ten, nxb, namXuatBan, soTrang, giaBan, soLuong);
        this.theLoai = theLoai;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    @Override
    public double tinhThanhTien() {
        return super.getGiaBan() * 0.6;
    }

    @Override
    public String toString() {
        return "1;" + super.toString() + ";" + theLoai;
    }
}
