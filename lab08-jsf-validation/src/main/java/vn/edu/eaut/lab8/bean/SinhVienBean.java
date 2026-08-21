package vn.edu.eaut.lab8.bean;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import vn.edu.eaut.lab8.model.SinhVien;
import vn.edu.eaut.lab8.repository.SinhVienRepository;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

@Named("sinhVienBean")
@SessionScoped
public class SinhVienBean implements Serializable {

    private SinhVien sinhVien = new SinhVien();
    private final SinhVienRepository repo = new SinhVienRepository();

    private boolean editMode = false;

    private String keyword;

    private final List<String> danhSachLop = Arrays.asList(
            "DCCNTT15.10.1", "DCCNTT15.10.2", "DCCNTT15.10.3", "DCCNTT15.11.1");

    public String save() {
        if (editMode) {
            repo.update(sinhVien);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Đã cập nhật sinh viên"));
        } else {
            repo.add(sinhVien);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Đã lưu sinh viên"));
        }
        resetForm();
        return null;
    }

    public String edit(int id) {
        repo.findById(id).ifPresent(sv -> {
            SinhVien copy = new SinhVien(sv.getId(), sv.getMaSinhVien(), sv.getHoTen(), sv.getEmail(), sv.getLop());
            this.sinhVien = copy;
            this.editMode = true;
        });
        return "sinhvien-form?faces-redirect=true";
    }

    public void delete(int id) {
        repo.delete(id);
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Đã xóa sinh viên"));
    }

    public String huy() {
        resetForm();
        return "sinhvien-list?faces-redirect=true";
    }

    private void resetForm() {
        this.sinhVien = new SinhVien();
        this.editMode = false;
    }

    public List<SinhVien> getDsSinhVien() {
        return repo.search(keyword);
    }

    public String timKiem() {
        return null;
    }

    public SinhVien getSinhVien() { return sinhVien; }
    public void setSinhVien(SinhVien sinhVien) { this.sinhVien = sinhVien; }

    public boolean isEditMode() { return editMode; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }

    public List<String> getDanhSachLop() { return danhSachLop; }
}