// ==================== YÊU CẦU 3 ====================
// Đưa class chứa main lên đầu để chạy trực tiếp được khi tên file có dấu &
class TrSTai_BTTHJava_Tuan10_11 {
    public static void main(String[] args) {
        Sach[] thuVien = {
                new SachGiaoKhoa("Toan 12", 20000, 10, true), // 10 * 20,000 = 200,000
                new SachGiaoKhoa("Ngu Van 12", 18000, 5, false), // 5 * 18,000 * 0.5 = 45,000
                new SachThamKhao("Lap trinh Java", 50000, 4, 15000) // 4 * 50,000 + 15,000 = 215,000
        };

        double tongTien = 0;
        for (Sach s : thuVien) {
            double thanhTien = s.tinhThanhTien();
            System.out.printf("%s - Thanh tien: %,.0f VND%n", s.getTenSach(), thanhTien);
            tongTien += thanhTien;
        }

        System.out.printf("Tong tien tat ca sach trong thu vien: %,.0f VND%n", tongTien);
    }
}

// ==================== YÊU CẦU 1 ====================
interface IThanhtien {
    public double tinhThanhTien();
}

// ==================== YÊU CẦU 2 ====================
// Trừu tượng & Đóng gói
abstract class Sach implements IThanhtien {
    private String tenSach;
    private double donGia;
    private int soLuong;

    public Sach(String tenSach, double donGia, int soLuong) {
        this.tenSach = tenSach;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getTenSach() {
        return tenSach;
    }

    public double getDonGia() {
        return donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    @Override
    public abstract double tinhThanhTien();
}

// Kế thừa & Đa hình
class SachGiaoKhoa extends Sach {
    private boolean sachMoi; // true: sách mới, false: sách cũ

    public SachGiaoKhoa(String tenSach, double donGia, int soLuong, boolean sachMoi) {
        super(tenSach, donGia, soLuong);
        this.sachMoi = sachMoi;
    }

    @Override
    public double tinhThanhTien() {
        if (sachMoi) {
            return getSoLuong() * getDonGia();
        } else {
            return getSoLuong() * getDonGia() * 0.5; // Sách cũ tính 50%
        }
    }
}

// Kế thừa & Đa hình
class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String tenSach, double donGia, int soLuong, double thue) {
        super(tenSach, donGia, soLuong);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }
}
