package kiemTraCuoiKi;

public class SachGiaoKhoa extends DanhMuc{ //2
    private int khoiLop;

    public SachGiaoKhoa(String ma, String ten, String nxb, int namXuatBan, int soTrang, double giaBan, int soLuong, int khoiLop) {
        super(ma, ten, nxb, namXuatBan, soTrang, giaBan, soLuong);
        this.khoiLop = khoiLop;
    }

    public int getKhoiLop() {
        return khoiLop;
    }

    public void setKhoiLop(int khoiLop) {
        this.khoiLop = khoiLop;
    }

    @Override
    public double tinhThanhTien(){
        return super.getGiaBan() * 0.5;
    }

    @Override
    public String toString() {
        return "2;" + super.toString() + ";" + khoiLop;
    }
}
