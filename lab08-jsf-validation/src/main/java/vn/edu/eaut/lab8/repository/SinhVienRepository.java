package vn.edu.eaut.lab8.repository;

import vn.edu.eaut.lab8.model.SinhVien;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SinhVienRepository implements Serializable {

    private static final List<SinhVien> data = new ArrayList<>();
    private static int autoId = 3;

    static {
        data.add(new SinhVien(1, "20240001", "Nguyễn Văn An", "an@gmail.com", "DCCNTT15.10.1"));
        data.add(new SinhVien(2, "20240002", "Trần Thị Bình", "binh@gmail.com", "DCCNTT15.10.2"));
    }

    public List<SinhVien> findAll() {
        return data;
    }

    public Optional<SinhVien> findById(int id) {
        return data.stream().filter(x -> x.getId() == id).findFirst();
    }

    public void add(SinhVien sv) {
        sv.setId(autoId++);
        data.add(sv);
    }

    public void update(SinhVien sv) {
        for (SinhVien existing : data) {
            if (existing.getId() == sv.getId()) {
                existing.setMaSinhVien(sv.getMaSinhVien());
                existing.setHoTen(sv.getHoTen());
                existing.setEmail(sv.getEmail());
                existing.setLop(sv.getLop());
                return;
            }
        }
    }

    public void delete(int id) {
        data.removeIf(x -> x.getId() == id);
    }

    public List<SinhVien> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return data;
        }
        String kw = keyword.trim().toLowerCase();
        List<SinhVien> result = new ArrayList<>();
        for (SinhVien sv : data) {
            if (sv.getHoTen().toLowerCase().contains(kw) || sv.getLop().toLowerCase().contains(kw)) {
                result.add(sv);
            }
        }
        return result;
    }
}