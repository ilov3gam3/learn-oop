package kiemTraCuoiKi;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class DanhMucSach {
    private ArrayList<DanhMuc> danhMucs;
    private final String tenFile = "src/kiemTraCuoiKi/sach.txt";

    public DanhMucSach() {
        this.danhMucs = new ArrayList<>();
    }

    public void docFile(){
        try {
            Scanner scanner = new Scanner(new File(tenFile));
            while (scanner.hasNextLine()){
                String line = scanner.nextLine();
                String[] lines = line.split(";");
                int namXuatBan = Integer.parseInt(lines[4]);
                int soTrang = Integer.parseInt(lines[5]);
                double giaBan = Double.parseDouble(lines[6]);
                int soLuong = Integer.parseInt(lines[7]);
                if (lines[0].equals("1")){
                    TieuThuyet tieuThuyet = new TieuThuyet(lines[1], lines[2], lines[3], namXuatBan, soTrang, giaBan, soLuong, lines[8]);
                    danhMucs.add(tieuThuyet);
                } else if (lines[0].equals("2")){
                    int khoiLop = Integer.parseInt(lines[8]);
                    SachGiaoKhoa sachGiaoKhoa = new SachGiaoKhoa(lines[1], lines[2], lines[3], namXuatBan, soTrang, giaBan, soLuong, khoiLop);
                    danhMucs.add(sachGiaoKhoa);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public void ghiFile(){
        try {
            FileWriter fileWriter = new FileWriter(tenFile);
            String content = "";
            for (int i = 0; i < danhMucs.size(); i++) {
                content += danhMucs.get(i).toString() + "\n";
            }
            fileWriter.write(content);
            fileWriter.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void themSach(DanhMuc danhMuc){
        danhMucs.add(danhMuc);
    }

    public double tongTienNam(int nam){
        double tongTien = 0;
        for (int i = 0; i < danhMucs.size(); i++) {
            if (danhMucs.get(i).getNamXuatBan() == nam){
                tongTien += danhMucs.get(i).getGiaBan();
            }
        }
        return tongTien;
    }

    public void sapXepTheoNam(){
        for (int i = 0; i < danhMucs.size(); i++) {
            for (int j = 0; j < danhMucs.size() - 1 ; j++) {
                if (danhMucs.get(j).getNamXuatBan() > danhMucs.get(j + 1).getNamXuatBan()){
                    DanhMuc temp = danhMucs.get(j);
                    danhMucs.set(j, danhMucs.get(j+1));
                    danhMucs.set(j+1, temp);
                }
            }
        }
    }

    static void main() {
        DanhMucSach danhMucSach = new DanhMucSach();
        danhMucSach.docFile();
        danhMucSach.sapXepTheoNam();
        danhMucSach.ghiFile();
    }
}
