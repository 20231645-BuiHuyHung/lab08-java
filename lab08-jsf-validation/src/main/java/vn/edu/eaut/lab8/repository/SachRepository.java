package vn.edu.eaut.lab8.repository;

import vn.edu.eaut.lab8.model.Sach;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SachRepository implements Serializable {

    private static final List<Sach> data = new ArrayList<>();
    private static int autoId = 3;

    static {
        data.add(new Sach(1, "Lập trình Java căn bản", "Nguyễn Văn A", 2020));
        data.add(new Sach(2, "Jakarta EE thực chiến", "Trần Thị B", 2023));
    }

    public List<Sach> findAll() { return data; }

    public void add(Sach s) {
        s.setId(autoId++);
        data.add(s);
    }

    public void delete(int id) {
        data.removeIf(x -> x.getId() == id);
    }
}