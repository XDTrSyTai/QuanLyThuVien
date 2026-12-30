import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.text.DecimalFormat;
import java.time.Year;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * BÀI TẬP CUỐI KÌ - THỰC HÀNH LẬP TRÌNH HƯỚNG ĐỐI TƯỢNG (OOP)
 * Họ và tên sinh viên: Trương Sỹ Tài
 * Tên file: TRUONGSYTAI_THLTHDT_BTCK.java
 *
 * Nội dung tích hợp đầy đủ Cột 1 - Cột 2 - Cột 3 - Cột 4:
 * - Cột 1: Xây dựng lớp Sach, đóng gói (private), constructor, getter/setter, tạo đối tượng trong main.
 * - Cột 2: Interface ITinhTien, lớp trừu tượng Sach, lớp con SachGiaoKhoa & SachThamKhao,
 *          ghi đè tinhThanhTien() và toString(), đa hình với ArrayList<Sach>.
 * - Cột 3: Lớp DSSach quản lý danh sách (thêm, sửa, xóa, tìm kiếm, hiển thị, sắp xếp),
 *          thống kê tổng tiền, trung bình đơn giá STK, xuất SGK theo NXB,
 *          kiểm tra dữ liệu (năm xuất bản, số lượng,...) và xử lý ngoại lệ (throw, throws, try-catch).
 * - Cột 4: Đọc/ghi file SACH.TXT bằng FileReader/BufferedReader và FileWriter/BufferedWriter,
 *          kiểm tra dữ liệu sau khi đọc file, menu tương tác hoàn chỉnh.
 */

// ==================== CỘT 2: INTERFACE ITinhTien ====================
interface ITinhTien {
    double tinhThanhTien();
}

// ==================== CỘT 1 & CỘT 2: LỚP TRỪU TƯỢNG Sach ====================
abstract class Sach implements ITinhTien {
    // Tính đóng gói (Encapsulation): các thuộc tính đều là private
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    // Constructor không tham số
    public Sach() {
    }

    // Constructor đầy đủ tham số (gọi setter để kiểm tra dữ liệu hợp lệ)
    public Sach(String maSach, String tenSach, String nhaXuatBan, int namXuatBan, double donGia, int soLuong) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    // Đầy đủ Getter và Setter kết hợp kiểm tra dữ liệu & phát sinh ngoại lệ (Cột 1 & Cột 3)
    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã sách không được để trống!");
        }
        if (maSach.contains(";")) {
            throw new IllegalArgumentException("Mã sách không được chứa ký tự ';'!");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên sách không được để trống!");
        }
        if (tenSach.contains(";")) {
            throw new IllegalArgumentException("Tên sách không được chứa ký tự ';'!");
        }
        this.tenSach = tenSach.trim();
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nhà xuất bản không được để trống!");
        }
        if (nhaXuatBan.contains(";")) {
            throw new IllegalArgumentException("Nhà xuất bản không được chứa ký tự ';'!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    // Cột 3 - Mục 6 & 7: Kiểm tra năm xuất bản (> 0 và <= năm hiện tại)
    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException(
                    "Năm xuất bản không hợp lệ (" + namXuatBan + "). Phải từ 1 đến " + namHienTai + "!");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia <= 0) {
            throw new IllegalArgumentException("Đơn giá không hợp lệ (" + donGia + "). Đơn giá phải lớn hơn 0!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    // Cột 3 - Mục 6 & 7: Kiểm tra số lượng (>= 0)
    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("Số lượng không hợp lệ (" + soLuong + "). Số lượng không được âm!");
        }
        this.soLuong = soLuong;
    }

    // Phương thức trừu tượng tính thành tiền (các lớp con bắt buộc ghi đè)
    @Override
    public abstract double tinhThanhTien();

    // Phương thức trừu tượng chuyển đối tượng thành chuỗi để ghi ra file SACH.TXT
    public abstract String toFileString();

    // Ghi đè toString() hiển thị thông tin chung của sách
    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#,##0");
        return String.format("Mã: %-6s | Tên: %-24s | NXB: %-16s | Năm XB: %-4d | Đơn giá: %10s VNĐ | SL: %-3d",
                maSach, tenSach, nhaXuatBan, namXuatBan, df.format(donGia), soLuong);
    }
}

// ==================== CỘT 2: LỚP SachGiaoKhoa KẾ THỪA Sach ====================
class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" (mới) hoặc "cu" (cũ)

    public SachGiaoKhoa() {
        super();
        this.tinhTrang = "moi";
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
            double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null || tinhTrang.trim().isEmpty()) {
            throw new IllegalArgumentException("Tình trạng sách không được để trống!");
        }
        String tt = tinhTrang.trim();
        if (tt.equalsIgnoreCase("moi") || tt.equalsIgnoreCase("mới")) {
            this.tinhTrang = "moi";
        } else if (tt.equalsIgnoreCase("cu") || tt.equalsIgnoreCase("cũ")) {
            this.tinhTrang = "cu";
        } else {
            throw new IllegalArgumentException("Tình trạng chỉ nhận 'moi' (mới) hoặc 'cu' (cũ)!");
        }
    }

    // Ghi đè tinhThanhTien(): sách mới = SL * đơn giá; sách cũ = SL * đơn giá * 50%
    @Override
    public double tinhThanhTien() {
        if (tinhTrang != null && (tinhTrang.equalsIgnoreCase("moi") || tinhTrang.equalsIgnoreCase("mới"))) {
            return getSoLuong() * getDonGia();
        } else {
            return getSoLuong() * getDonGia() * 0.5;
        }
    }

    @Override
    public String toFileString() {
        return "SGK;" + getMaSach() + ";" + getTenSach() + ";" + getNhaXuatBan() + ";"
                + getNamXuatBan() + ";" + getDonGia() + ";" + getSoLuong() + ";" + tinhTrang;
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#,##0");
        String hienThiTT = (tinhTrang != null && tinhTrang.equalsIgnoreCase("moi")) ? "Mới" : "Cũ";
        return "[SGK] " + super.toString()
                + String.format(" | Tình trạng: %-4s | Thành tiền: %12s VNĐ",
                        hienThiTT, df.format(tinhThanhTien()));
    }
}

// ==================== CỘT 2: LỚP SachThamKhao KẾ THỪA Sach ====================
class SachThamKhao extends Sach {
    private double thue; // Tiền thuế (>= 0)

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
            double donGia, int soLuong, double thue) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Tiền thuế không hợp lệ (" + thue + "). Thuế không được âm!");
        }
        this.thue = thue;
    }

    // Ghi đè tinhThanhTien(): thành tiền = SL * đơn giá + thuế
    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString() {
        return "STK;" + getMaSach() + ";" + getTenSach() + ";" + getNhaXuatBan() + ";"
                + getNamXuatBan() + ";" + getDonGia() + ";" + getSoLuong() + ";" + thue;
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#,##0");
        return "[STK] " + super.toString()
                + String.format(" | Thuế: %7s VNĐ | Thành tiền: %12s VNĐ",
                        df.format(thue), df.format(tinhThanhTien()));
    }
}

// ==================== CỘT 3 & CỘT 4: LỚP QUẢN LÝ DANH SÁCH DSSach ====================
class DSSach {
    private ArrayList<Sach> dsSach;

    public DSSach() {
        dsSach = new ArrayList<Sach>();
    }

    public ArrayList<Sach> getDsSach() {
        return dsSach;
    }

    public int laySoLuongDauSach() {
        return dsSach.size();
    }

    // Kiểm tra mã sách đã tồn tại hay chưa
    public boolean kiemTraTrungMa(String maSach) {
        if (maSach == null) {
            return false;
        }
        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return true;
            }
        }
        return false;
    }

    // 1. Thêm sách vào danh sách (phát sinh ngoại lệ nếu trùng mã hoặc dữ liệu null)
    public void themSach(Sach sachMoi) throws Exception {
        if (sachMoi == null) {
            throw new Exception("Đối tượng sách không hợp lệ!");
        }
        if (kiemTraTrungMa(sachMoi.getMaSach())) {
            throw new Exception("Mã sách '" + sachMoi.getMaSach() + "' đã tồn tại trong thư viện!");
        }
        dsSach.add(sachMoi);
    }

    // 2. Tìm sách theo mã (phát sinh ngoại lệ nếu không tìm thấy)
    public Sach timSachTheoMa(String maSach) throws Exception {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã sách cần tìm không được để trống!");
        }
        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return s;
            }
        }
        throw new Exception("Không tìm thấy cuốn sách nào có mã: " + maSach);
    }

    // 3. Tìm sách theo từ khóa tên sách (phát sinh ngoại lệ nếu không tìm thấy)
    public ArrayList<Sach> timSachTheoTen(String tuKhoa) throws Exception {
        if (tuKhoa == null || tuKhoa.trim().isEmpty()) {
            throw new IllegalArgumentException("Từ khóa tên sách không được để trống!");
        }
        ArrayList<Sach> ketQua = new ArrayList<Sach>();
        String tk = tuKhoa.trim().toLowerCase();
        for (Sach s : dsSach) {
            if (s.getTenSach().toLowerCase().contains(tk)) {
                ketQua.add(s);
            }
        }
        if (ketQua.isEmpty()) {
            throw new Exception("Không tìm thấy sách nào có tên chứa từ khóa: \"" + tuKhoa + "\"");
        }
        return ketQua;
    }

    // 4. Xóa sách theo mã (phát sinh ngoại lệ nếu không tìm thấy sách)
    public void xoaSach(String maSach) throws Exception {
        Sach sachCanXoa = timSachTheoMa(maSach);
        dsSach.remove(sachCanXoa);
    }

    // 5. Sửa thông tin sách theo mã (kiểm tra hợp lệ toàn bộ trước khi cập nhật)
    public void suaSach(String maSach, String tenMoi, String nxbMoi, int namXBMoi,
            double donGiaMoi, int soLuongMoi, String thuocTinhRiengMoi) throws Exception {
        Sach sachCanSua = timSachTheoMa(maSach);

        // Tạo đối tượng tạm để kiểm tra toàn bộ ràng buộc dữ liệu trước khi gán
        if (sachCanSua instanceof SachGiaoKhoa) {
            SachGiaoKhoa tam = new SachGiaoKhoa(
                    sachCanSua.getMaSach(), tenMoi, nxbMoi, namXBMoi, donGiaMoi, soLuongMoi, thuocTinhRiengMoi);
            sachCanSua.setTenSach(tam.getTenSach());
            sachCanSua.setNhaXuatBan(tam.getNhaXuatBan());
            sachCanSua.setNamXuatBan(tam.getNamXuatBan());
            sachCanSua.setDonGia(tam.getDonGia());
            sachCanSua.setSoLuong(tam.getSoLuong());
            ((SachGiaoKhoa) sachCanSua).setTinhTrang(tam.getTinhTrang());
        } else if (sachCanSua instanceof SachThamKhao) {
            double thueMoi = Double.parseDouble(thuocTinhRiengMoi);
            SachThamKhao tam = new SachThamKhao(
                    sachCanSua.getMaSach(), tenMoi, nxbMoi, namXBMoi, donGiaMoi, soLuongMoi, thueMoi);
            sachCanSua.setTenSach(tam.getTenSach());
            sachCanSua.setNhaXuatBan(tam.getNhaXuatBan());
            sachCanSua.setNamXuatBan(tam.getNamXuatBan());
            sachCanSua.setDonGia(tam.getDonGia());
            sachCanSua.setSoLuong(tam.getSoLuong());
            ((SachThamKhao) sachCanSua).setThue(tam.getThue());
        }
    }

    // 6. Hiển thị tất cả sách trong thư viện bằng đa hình (gọi toString() của từng loại sách)
    public void hienThiTatCa() {
        if (dsSach.isEmpty()) {
            System.out.println(">> Danh sách sách trong thư viện hiện đang trống!");
            return;
        }
        System.out.println("-----------------------------------------------------------------------------------------------------------------------");
        for (int i = 0; i < dsSach.size(); i++) {
            System.out.printf("%2d. %s%n", (i + 1), dsSach.get(i).toString());
        }
        System.out.println("-----------------------------------------------------------------------------------------------------------------------");
        System.out.println("Tổng số đầu sách: " + dsSach.size());
    }

    // 7. Hiển thị riêng từng loại sách bằng đa hình (Cột 2 - Mục 5)
    public void hienThiTheoTungLoai() {
        if (dsSach.isEmpty()) {
            System.out.println(">> Danh sách sách hiện đang trống!");
            return;
        }

        System.out.println("\n--- DANH SÁCH SÁCH GIÁO KHOA ---");
        int demSGK = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                demSGK++;
                System.out.println(demSGK + ". " + s.toString());
            }
        }
        if (demSGK == 0) {
            System.out.println("(Không có sách giáo khoa nào)");
        }

        System.out.println("\n--- DANH SÁCH SÁCH THAM KHẢO ---");
        int demSTK = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                demSTK++;
                System.out.println(demSTK + ". " + s.toString());
            }
        }
        if (demSTK == 0) {
            System.out.println("(Không có sách tham khảo nào)");
        }
    }

    // Tính tổng thành tiền sách giáo khoa
    public double tinhTongTienSGK() {
        double tong = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    // Tính tổng thành tiền sách tham khảo
    public double tinhTongTienSTK() {
        double tong = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    // Tính tổng thành tiền tất cả sách bằng đa hình
    public double tinhTongTienTatCa() {
        double tong = 0;
        for (Sach s : dsSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    // 8. Thống kê tổng tiền từng loại sách và tổng tiền tất cả sách (Cột 2.5 & Cột 3.3)
    public void thongKeTongTien() {
        DecimalFormat df = new DecimalFormat("#,##0");
        double tongTienSGK = tinhTongTienSGK();
        double tongTienSTK = tinhTongTienSTK();
        double tongTienTatCa = tinhTongTienTatCa();
        int soDauSGK = 0, tongCuonSGK = 0;
        int soDauSTK = 0, tongCuonSTK = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                soDauSGK++;
                tongCuonSGK += s.getSoLuong();
            } else if (s instanceof SachThamKhao) {
                soDauSTK++;
                tongCuonSTK += s.getSoLuong();
            }
        }

        System.out.println("==================== THỐNG KÊ THÀNH TIỀN SÁCH ====================");
        System.out.println("1. Sách Giáo Khoa : " + soDauSGK + " đầu sách (" + tongCuonSGK + " cuốn) -> Tổng tiền: "
                + df.format(tongTienSGK) + " VNĐ");
        System.out.println("2. Sách Tham Khảo : " + soDauSTK + " đầu sách (" + tongCuonSTK + " cuốn) -> Tổng tiền: "
                + df.format(tongTienSTK) + " VNĐ");
        System.out.println("------------------------------------------------------------------");
        System.out.println(">> TỔNG TIỀN TẤT CẢ SÁCH TRONG THƯ VIỆN: " + df.format(tongTienTatCa) + " VNĐ");
        System.out.println("==================================================================");
    }

    // 9. Tính trung bình đơn giá sách tham khảo (Cột 3 - Mục 4)
    public double tinhTrungBinhDonGiaSTK() throws Exception {
        double tongDonGia = 0;
        int demSTK = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                demSTK++;
            }
        }
        if (demSTK == 0) {
            throw new Exception("Không có sách tham khảo nào trong danh sách để tính trung bình đơn giá!");
        }
        return tongDonGia / demSTK;
    }

    // 10. Xuất sách giáo khoa theo nhà xuất bản (Cột 3 - Mục 5)
    public void xuatSGKTheoNXB(String tenNXB) throws Exception {
        if (tenNXB == null || tenNXB.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên nhà xuất bản không được để trống!");
        }
        int dem = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(tenNXB.trim())) {
                if (dem == 0) {
                    System.out.println("\n=== SÁCH GIÁO KHOA CỦA NHÀ XUẤT BẢN: \"" + tenNXB.trim() + "\" ===");
                }
                dem++;
                System.out.println(dem + ". " + s.toString());
            }
        }
        if (dem == 0) {
            throw new Exception("Không tìm thấy sách giáo khoa nào thuộc NXB \"" + tenNXB.trim() + "\"!");
        }
    }

    // 11. Phần bổ sung hợp lý: Sắp xếp danh sách sách theo thành tiền giảm dần (thuật toán đổi chỗ cơ bản)
    public void sapXepTheoThanhTienGiamDan() {
        for (int i = 0; i < dsSach.size() - 1; i++) {
            for (int j = i + 1; j < dsSach.size(); j++) {
                if (dsSach.get(i).tinhThanhTien() < dsSach.get(j).tinhThanhTien()) {
                    Sach tam = dsSach.get(i);
                    dsSach.set(i, dsSach.get(j));
                    dsSach.set(j, tam);
                }
            }
        }
    }

    // 12. Ghi dữ liệu sách vào file SACH.TXT bằng FileWriter và BufferedWriter (Cột 4 - Mục 3)
    public void ghiFile(String tenFile) throws IOException {
        FileWriter fw = null;
        BufferedWriter bw = null;
        try {
            fw = new FileWriter(tenFile);
            bw = new BufferedWriter(fw);
            for (Sach s : dsSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        } finally {
            if (bw != null) {
                bw.close();
            }
            if (fw != null) {
                fw.close();
            }
        }
    }

    // 13. Đọc dữ liệu sách từ file SACH.TXT bằng FileReader và BufferedReader (Cột 4 - Mục 4 & 5)
    public void docFile(String tenFile) throws IOException {
        FileReader fr = null;
        BufferedReader br = null;
        ArrayList<Sach> dsTam = new ArrayList<Sach>();
        int soDong = 0;
        int soDongHopLe = 0;
        int soDongLoi = 0;

        try {
            fr = new FileReader(tenFile);
            br = new BufferedReader(fr);
            String dong;

            while ((dong = br.readLine()) != null) {
                soDong++;
                if (dong.startsWith("\uFEFF")) {
                    dong = dong.substring(1);
                }
                dong = dong.trim();
                if (dong.isEmpty()) {
                    continue;
                }

                try {
                    String[] parts = dong.split(";");
                    if (parts.length != 8) {
                        throw new IllegalArgumentException("Sai định dạng cột (cần đủ 8 trường phân cách bởi dấu ';')");
                    }

                    String loai = parts[0].trim();
                    String ma = parts[1].trim();
                    String ten = parts[2].trim();
                    String nxb = parts[3].trim();
                    int namXB = Integer.parseInt(parts[4].trim());
                    double donGia = Double.parseDouble(parts[5].trim());
                    int soLuong = Integer.parseInt(parts[6].trim());

                    // Kiểm tra trùng mã sách trong các dòng đã đọc từ file
                    for (Sach daCo : dsTam) {
                        if (daCo.getMaSach().equalsIgnoreCase(ma)) {
                            throw new IllegalArgumentException("Trùng mã sách '" + ma + "' trong file");
                        }
                    }

                    Sach sachDocDuoc;
                    if (loai.equalsIgnoreCase("SGK")) {
                        String tinhTrang = parts[7].trim();
                        sachDocDuoc = new SachGiaoKhoa(ma, ten, nxb, namXB, donGia, soLuong, tinhTrang);
                    } else if (loai.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(parts[7].trim());
                        sachDocDuoc = new SachThamKhao(ma, ten, nxb, namXB, donGia, soLuong, thue);
                    } else {
                        throw new IllegalArgumentException("Loại sách '" + loai + "' không hợp lệ (chỉ nhận SGK hoặc STK)");
                    }

                    dsTam.add(sachDocDuoc);
                    soDongHopLe++;
                } catch (NumberFormatException e) {
                    soDongLoi++;
                    System.out.println("  [Lỗi dữ liệu dòng " + soDong + "] Sai kiểu số: " + dong);
                } catch (IllegalArgumentException e) {
                    soDongLoi++;
                    System.out.println("  [Lỗi dữ liệu dòng " + soDong + "] " + e.getMessage());
                }
            }
        } finally {
            if (br != null) {
                br.close();
            }
            if (fr != null) {
                fr.close();
            }
        }

        // Cập nhật danh sách và thực hiện bước kiểm tra dữ liệu sau khi đọc file (Cột 4 - Mục 5)
        this.dsSach = dsTam;
        kiemTraDuLieuSauKhiDoc(tenFile, soDongHopLe, soDongLoi);
    }

    // Cột 4 - Mục 5: Kiểm tra dữ liệu sau khi đọc file
    public void kiemTraDuLieuSauKhiDoc(String tenFile, int soDongHopLe, int soDongLoi) {
        int namHienTai = Year.now().getValue();
        int hopLe = 0;

        for (Sach s : dsSach) {
            boolean duLieuDung = s.getMaSach() != null && !s.getMaSach().isEmpty()
                    && s.getTenSach() != null && !s.getTenSach().isEmpty()
                    && s.getNamXuatBan() > 0 && s.getNamXuatBan() <= namHienTai
                    && s.getDonGia() > 0
                    && s.getSoLuong() >= 0
                    && s.tinhThanhTien() >= 0;
            if (duLieuDung) {
                hopLe++;
            }
        }

        System.out.println("\n--- KẾT QUẢ KIỂM TRA DỮ LIỆU SAU KHI ĐỌC FILE (" + tenFile + ") ---");
        System.out.println(" + Số dòng đọc thành công : " + soDongHopLe + " sách");
        System.out.println(" + Số dòng bị lỗi bỏ qua  : " + soDongLoi + " dòng");
        System.out.println(" + Kiểm tra tính toàn vẹn : " + hopLe + "/" + dsSach.size() + " sách đạt chuẩn hợp lệ.");
    }
}

// ==================== LỚP CHÍNH CHỨA HÀM MAIN & MENU (CỘT 1, 2, 3, 4) ====================
public class TRUONGSYTAI_THLTHDT_BTCK {
    private static final String TEN_FILE = "SACH.TXT";
    private static final Scanner sc = new Scanner(System.in);
    private static final DecimalFormat df = new DecimalFormat("#,##0");
    private static final DSSach quanLySach = new DSSach();

    public static void main(String[] args) {
        // Hỗ trợ hiển thị tiếng Việt UTF-8 trên màn hình console Windows
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (Exception e) {
            // Giữ nguyên cấu hình mặc định nếu hệ thống không hỗ trợ
        }

        // CỘT 1 - Mục 5 & CỘT 2 - Mục 5: Tạo các đối tượng sách trong main và hiển thị thông tin
        khoiTaoVaHienThiBanDau();

        // Nếu chưa có file SACH.TXT thì tạo sẵn file mẫu để tiện kiểm thử đọc/ghi file ngay
        File file = new File(TEN_FILE);
        if (!file.exists()) {
            try {
                quanLySach.ghiFile(TEN_FILE);
                System.out.println(">> Đã khởi tạo file dữ liệu mặc định: " + TEN_FILE);
            } catch (IOException e) {
                System.out.println(">> Không thể tạo file mặc định: " + e.getMessage());
            }
        }

        // CỘT 4 - Mục 6: Thiết kế menu để lựa chọn các chức năng
        int luaChon = -1;
        do {
            inMenu();
            System.out.print("Mời bạn chọn chức năng [0 - 13]: ");
            if (!sc.hasNextLine()) {
                break;
            }
            String nhap = sc.nextLine().trim();

            try {
                luaChon = Integer.parseInt(nhap);
            } catch (NumberFormatException e) {
                System.out.println(">> [Lỗi nhập liệu] Vui lòng nhập một số nguyên từ 0 đến 13!");
                luaChon = -1;
                continue;
            }

            System.out.println();
            switch (luaChon) {
                case 1:
                    System.out.println("=== [1] DANH SÁCH TẤT CẢ SÁCH TRONG THƯ VIỆN (ĐA HÌNH) ===");
                    quanLySach.hienThiTatCa();
                    break;
                case 2:
                    System.out.println("=== [2] HIỂN THỊ SÁCH THEO TỪNG LOẠI ===");
                    quanLySach.hienThiTheoTungLoai();
                    break;
                case 3:
                    chucNangThemSach();
                    break;
                case 4:
                    chucNangSuaSach();
                    break;
                case 5:
                    chucNangXoaSach();
                    break;
                case 6:
                    chucNangTimKiemSach();
                    break;
                case 7:
                    quanLySach.thongKeTongTien();
                    break;
                case 8:
                    chucNangTinhTrungBinhDonGiaSTK();
                    break;
                case 9:
                    chucNangXuatSGKTheoNXB();
                    break;
                case 10:
                    quanLySach.sapXepTheoThanhTienGiamDan();
                    System.out.println(">> Đã sắp xếp danh sách sách theo thành tiền giảm dần:");
                    quanLySach.hienThiTatCa();
                    break;
                case 11:
                    chucNangGhiFile();
                    break;
                case 12:
                    chucNangDocFile();
                    break;
                case 13:
                    minhHoaXuLyNgoaiLe();
                    break;
                case 0:
                    System.out.println("==============================================================");
                    System.out.println("  Cảm ơn bạn đã sử dụng chương trình Quản Lý Thư Viện!");
                    System.out.println("  Sinh viên thực hiện: Trương Sỹ Tài");
                    System.out.println("==============================================================");
                    break;
                default:
                    System.out.println(">> Lựa chọn không hợp lệ! Vui lòng chọn từ 0 đến 13.");
                    break;
            }
        } while (luaChon != 0);
    }

    // Khởi tạo đối tượng trong main và hiển thị thông tin (đáp ứng Cột 1 & Cột 2)
    private static void khoiTaoVaHienThiBanDau() {
        try {
            Sach s1 = new SachGiaoKhoa("SGK01", "Toan 12", "Giao Duc", 2024, 50000, 10, "moi");
            Sach s2 = new SachGiaoKhoa("SGK02", "Ngu Van 12", "Giao Duc", 2023, 60000, 20, "cu");
            Sach s3 = new SachGiaoKhoa("SGK03", "Tieng Anh 11", "Kim Dong", 2024, 45000, 15, "moi");

            Sach s4 = new SachThamKhao("STK01", "Lap trinh Java co ban", "Dai hoc Quoc gia", 2024, 120000, 5, 10000);
            Sach s5 = new SachThamKhao("STK02", "Cau truc du lieu va GT", "Khoa hoc Ky thuat", 2023, 150000, 8, 15000);
            Sach s6 = new SachThamKhao("STK03", "Co so du lieu SQL", "Tong Hop", 2022, 90000, 10, 8000);

            quanLySach.themSach(s1);
            quanLySach.themSach(s2);
            quanLySach.themSach(s3);
            quanLySach.themSach(s4);
            quanLySach.themSach(s5);
            quanLySach.themSach(s6);

            System.out.println("================ KHỞI TẠO ĐỐI TƯỢNG SÁCH BAN ĐẦU TRONG MAIN ================");
            quanLySach.hienThiTatCa();
        } catch (Exception e) {
            System.out.println(">> Lỗi khởi tạo dữ liệu mẫu: " + e.getMessage());
        }
    }

    private static void inMenu() {
        System.out.println("\n==================== CHƯƠNG TRÌNH QUẢN LÝ THƯ VIỆN ====================");
        System.out.println("  1. Hiển thị tất cả sách trong thư viện (đa hình)");
        System.out.println("  2. Hiển thị danh sách từng loại sách (SGK & STK)");
        System.out.println("  3. Thêm sách mới (Sách giáo khoa / Sách tham khảo)");
        System.out.println("  4. Sửa thông tin sách theo mã sách");
        System.out.println("  5. Xóa sách theo mã sách");
        System.out.println("  6. Tìm kiếm sách (theo mã sách hoặc theo tên sách)");
        System.out.println("  7. Thống kê tổng tiền từng loại sách và tổng tiền tất cả sách");
        System.out.println("  8. Tính trung bình cộng đơn giá sách tham khảo");
        System.out.println("  9. Xuất các sách giáo khoa theo nhà xuất bản");
        System.out.println(" 10. Sắp xếp sách theo thành tiền giảm dần");
        System.out.println(" 11. Ghi danh sách sách vào file " + TEN_FILE);
        System.out.println(" 12. Đọc danh sách sách từ file " + TEN_FILE + " và kiểm tra dữ liệu");
        System.out.println(" 13. Minh họa phát sinh & xử lý ngoại lệ (năm XB, số lượng, mã sách)");
        System.out.println("  0. Thoát chương trình");
        System.out.println("=======================================================================");
    }

    // Chức năng 3: Thêm sách mới có bắt ngoại lệ đầy đủ
    private static void chucNangThemSach() {
        System.out.println("=== [3] THÊM SÁCH MỚI VÀO THƯ VIỆN ===");
        try {
            System.out.print("Chọn loại sách cần thêm (1 - Sách giáo khoa, 2 - Sách tham khảo): ");
            int loai = Integer.parseInt(sc.nextLine().trim());
            if (loai != 1 && loai != 2) {
                throw new IllegalArgumentException("Loại sách không hợp lệ! Chỉ chọn 1 hoặc 2.");
            }

            System.out.print("Nhập mã sách: ");
            String ma = sc.nextLine().trim();
            if (quanLySach.kiemTraTrungMa(ma)) {
                throw new Exception("Mã sách '" + ma + "' đã tồn tại trong danh sách!");
            }

            System.out.print("Nhập tên sách: ");
            String ten = sc.nextLine().trim();

            System.out.print("Nhập nhà xuất bản: ");
            String nxb = sc.nextLine().trim();

            System.out.print("Nhập năm xuất bản (1 - " + Year.now().getValue() + "): ");
            int namXB = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Nhập đơn giá (> 0): ");
            double donGia = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Nhập số lượng (>= 0): ");
            int soLuong = Integer.parseInt(sc.nextLine().trim());

            Sach sachMoi;
            if (loai == 1) {
                System.out.print("Nhập tình trạng sách ('moi' hoặc 'cu'): ");
                String tinhTrang = sc.nextLine().trim();
                sachMoi = new SachGiaoKhoa(ma, ten, nxb, namXB, donGia, soLuong, tinhTrang);
            } else {
                System.out.print("Nhập tiền thuế (>= 0): ");
                double thue = Double.parseDouble(sc.nextLine().trim());
                sachMoi = new SachThamKhao(ma, ten, nxb, namXB, donGia, soLuong, thue);
            }

            quanLySach.themSach(sachMoi);
            System.out.println(">> Thêm sách thành công!");
            System.out.println("   " + sachMoi.toString());

        } catch (NumberFormatException e) {
            System.out.println(">> [Lỗi định dạng số] Năm xuất bản, đơn giá, số lượng hoặc thuế phải là số hợp lệ!");
        } catch (IllegalArgumentException e) {
            System.out.println(">> [Lỗi dữ liệu không hợp lệ] " + e.getMessage());
        } catch (Exception e) {
            System.out.println(">> [Lỗi thêm sách] " + e.getMessage());
        }
    }

    // Chức năng 4: Sửa thông tin sách theo mã (nhấn Enter để giữ nguyên thông tin cũ)
    private static void chucNangSuaSach() {
        System.out.println("=== [4] SỬA THÔNG TIN SÁCH ===");
        try {
            System.out.print("Nhập mã sách cần sửa: ");
            String ma = sc.nextLine().trim();
            Sach sachHienTai = quanLySach.timSachTheoMa(ma);

            System.out.println(">> Thông tin hiện tại:");
            System.out.println("   " + sachHienTai.toString());
            System.out.println("(Nhấn Enter nếu muốn giữ nguyên giá trị cũ)");

            System.out.print("Tên sách mới [" + sachHienTai.getTenSach() + "]: ");
            String tenMoi = sc.nextLine().trim();
            if (tenMoi.isEmpty()) {
                tenMoi = sachHienTai.getTenSach();
            }

            System.out.print("Nhà xuất bản mới [" + sachHienTai.getNhaXuatBan() + "]: ");
            String nxbMoi = sc.nextLine().trim();
            if (nxbMoi.isEmpty()) {
                nxbMoi = sachHienTai.getNhaXuatBan();
            }

            System.out.print("Năm xuất bản mới [" + sachHienTai.getNamXuatBan() + "]: ");
            String strNam = sc.nextLine().trim();
            int namXBMoi = strNam.isEmpty() ? sachHienTai.getNamXuatBan() : Integer.parseInt(strNam);

            System.out.print("Đơn giá mới [" + df.format(sachHienTai.getDonGia()) + "]: ");
            String strGia = sc.nextLine().trim();
            double donGiaMoi = strGia.isEmpty() ? sachHienTai.getDonGia() : Double.parseDouble(strGia);

            System.out.print("Số lượng mới [" + sachHienTai.getSoLuong() + "]: ");
            String strSL = sc.nextLine().trim();
            int soLuongMoi = strSL.isEmpty() ? sachHienTai.getSoLuong() : Integer.parseInt(strSL);

            String thuocTinhRiengMoi;
            if (sachHienTai instanceof SachGiaoKhoa) {
                String ttCu = ((SachGiaoKhoa) sachHienTai).getTinhTrang();
                System.out.print("Tình trạng mới ('moi'/'cu') [" + ttCu + "]: ");
                String strTT = sc.nextLine().trim();
                thuocTinhRiengMoi = strTT.isEmpty() ? ttCu : strTT;
            } else {
                double thueCu = ((SachThamKhao) sachHienTai).getThue();
                System.out.print("Tiền thuế mới [" + df.format(thueCu) + "]: ");
                String strThue = sc.nextLine().trim();
                thuocTinhRiengMoi = strThue.isEmpty() ? String.valueOf(thueCu) : strThue;
            }

            quanLySach.suaSach(ma, tenMoi, nxbMoi, namXBMoi, donGiaMoi, soLuongMoi, thuocTinhRiengMoi);
            System.out.println(">> Cập nhật thông tin sách thành công!");
            System.out.println("   " + sachHienTai.toString());

        } catch (NumberFormatException e) {
            System.out.println(">> [Lỗi định dạng số] Giá trị số nhập vào không hợp lệ!");
        } catch (IllegalArgumentException e) {
            System.out.println(">> [Lỗi dữ liệu không hợp lệ] " + e.getMessage());
        } catch (Exception e) {
            System.out.println(">> [Lỗi sửa sách] " + e.getMessage());
        }
    }

    // Chức năng 5: Xóa sách theo mã sách
    private static void chucNangXoaSach() {
        System.out.println("=== [5] XÓA SÁCH THEO MÃ SÁCH ===");
        try {
            System.out.print("Nhập mã sách cần xóa: ");
            String ma = sc.nextLine().trim();
            Sach s = quanLySach.timSachTheoMa(ma);
            System.out.println(">> Tìm thấy sách: " + s.toString());

            System.out.print("Bạn có chắc chắn muốn xóa sách này không? (y/n): ");
            String xacNhan = sc.nextLine().trim();
            if (xacNhan.equalsIgnoreCase("y")) {
                quanLySach.xoaSach(ma);
                System.out.println(">> Đã xóa thành công sách có mã: " + ma);
            } else {
                System.out.println(">> Đã hủy thao tác xóa sách.");
            }
        } catch (Exception e) {
            System.out.println(">> [Lỗi xóa sách] " + e.getMessage());
        }
    }

    // Chức năng 6: Tìm kiếm sách theo mã hoặc theo tên
    private static void chucNangTimKiemSach() {
        System.out.println("=== [6] TÌM KIẾM SÁCH ===");
        try {
            System.out.print("Chọn kiểu tìm kiếm (1 - Tìm theo mã sách, 2 - Tìm theo tên sách): ");
            int kieu = Integer.parseInt(sc.nextLine().trim());

            if (kieu == 1) {
                System.out.print("Nhập mã sách cần tìm: ");
                String ma = sc.nextLine().trim();
                Sach ketQua = quanLySach.timSachTheoMa(ma);
                System.out.println(">> Kết quả tìm kiếm:");
                System.out.println("   " + ketQua.toString());
            } else if (kieu == 2) {
                System.out.print("Nhập từ khóa tên sách cần tìm: ");
                String tuKhoa = sc.nextLine().trim();
                ArrayList<Sach> dsKetQua = quanLySach.timSachTheoTen(tuKhoa);
                System.out.println(">> Tìm thấy " + dsKetQua.size() + " sách phù hợp:");
                for (int i = 0; i < dsKetQua.size(); i++) {
                    System.out.println("   " + (i + 1) + ". " + dsKetQua.get(i).toString());
                }
            } else {
                System.out.println(">> Vui lòng chỉ chọn 1 hoặc 2!");
            }
        } catch (NumberFormatException e) {
            System.out.println(">> [Lỗi nhập liệu] Lựa chọn phải là số nguyên!");
        } catch (Exception e) {
            System.out.println(">> [Lỗi tìm kiếm] " + e.getMessage());
        }
    }

    // Chức năng 8: Tính trung bình đơn giá sách tham khảo
    private static void chucNangTinhTrungBinhDonGiaSTK() {
        System.out.println("=== [8] TÍNH TRUNG BÌNH ĐƠN GIÁ SÁCH THAM KHẢO ===");
        try {
            double trungBinh = quanLySach.tinhTrungBinhDonGiaSTK();
            System.out.println(">> Trung bình cộng đơn giá các sách tham khảo: " + df.format(trungBinh) + " VNĐ");
        } catch (Exception e) {
            System.out.println(">> [Thông báo] " + e.getMessage());
        }
    }

    // Chức năng 9: Xuất sách giáo khoa theo nhà xuất bản
    private static void chucNangXuatSGKTheoNXB() {
        System.out.println("=== [9] XUẤT SÁCH GIÁO KHOA THEO NHÀ XUẤT BẢN ===");
        try {
            System.out.print("Nhập tên nhà xuất bản cần tìm (VD: Giao Duc, Kim Dong): ");
            String nxb = sc.nextLine().trim();
            quanLySach.xuatSGKTheoNXB(nxb);
        } catch (Exception e) {
            System.out.println(">> [Thông báo] " + e.getMessage());
        }
    }

    // Chức năng 11: Ghi dữ liệu ra file SACH.TXT
    private static void chucNangGhiFile() {
        System.out.println("=== [11] GHI DỮ LIỆU SÁCH VÀO FILE " + TEN_FILE + " ===");
        try {
            quanLySach.ghiFile(TEN_FILE);
            System.out.println(">> Đã ghi thành công " + quanLySach.laySoLuongDauSach()
                    + " cuốn sách vào file " + TEN_FILE + "!");
        } catch (IOException e) {
            System.out.println(">> [Lỗi ghi file] " + e.getMessage());
        }
    }

    // Chức năng 12: Đọc dữ liệu từ file SACH.TXT và kiểm tra dữ liệu
    private static void chucNangDocFile() {
        System.out.println("=== [12] ĐỌC DỮ LIỆU SÁCH TỪ FILE " + TEN_FILE + " ===");
        try {
            quanLySach.docFile(TEN_FILE);
            System.out.println("\n>> Danh sách sách sau khi đọc từ file " + TEN_FILE + ":");
            quanLySach.hienThiTatCa();
        } catch (FileNotFoundException e) {
            System.out.println(">> [Lỗi đọc file] Không tìm thấy file " + TEN_FILE
                    + "! Vui lòng chọn chức năng 11 để ghi file trước.");
        } catch (IOException e) {
            System.out.println(">> [Lỗi đọc file] " + e.getMessage());
        }
    }

    // Chức năng 13: Minh họa trực tiếp các tình huống phát sinh & bắt ngoại lệ (hỗ trợ báo cáo vấn đáp Cột 3)
    private static void minhHoaXuLyNgoaiLe() {
        System.out.println("=== [13] MINH HỌA PHÁT SINH VÀ XỬ LÝ NGOẠI LỆ (CỘT 3) ===");

        // Tình huống 1: Năm xuất bản vượt quá năm hiện tại
        System.out.print("1. Thử tạo sách với năm xuất bản = 2050 -> ");
        try {
            Sach loiNam = new SachGiaoKhoa("TEST01", "Sach Loi Nam", "Giao Duc", 2050, 50000, 10, "moi");
            System.out.println(loiNam);
        } catch (IllegalArgumentException e) {
            System.out.println("Đã bắt ngoại lệ: " + e.getMessage());
        }

        // Tình huống 2: Số lượng sách bị âm
        System.out.print("2. Thử tạo sách với số lượng = -5       -> ");
        try {
            Sach loiSL = new SachThamKhao("TEST02", "Sach Loi SL", "Tong Hop", 2023, 80000, -5, 5000);
            System.out.println(loiSL);
        } catch (IllegalArgumentException e) {
            System.out.println("Đã bắt ngoại lệ: " + e.getMessage());
        }

        // Tình huống 3: Tìm kiếm mã sách không tồn tại
        System.out.print("3. Thử tìm sách mã 'KHONG_TON_TAI'      -> ");
        try {
            quanLySach.timSachTheoMa("KHONG_TON_TAI");
        } catch (Exception e) {
            System.out.println("Đã bắt ngoại lệ: " + e.getMessage());
        }
    }
}
