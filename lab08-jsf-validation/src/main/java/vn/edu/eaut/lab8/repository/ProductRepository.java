package vn.edu.eaut.lab8.repository;

import vn.edu.eaut.lab8.model.Product;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository implements Serializable {

    private static final List<Product> data = new ArrayList<>();
    private static int autoId = 3;

    static {
        data.add(new Product(1, "Bàn phím cơ", 590000.0, 20));
        data.add(new Product(2, "Chuột không dây", 250000.0, 35));
    }

    public List<Product> findAll() { return data; }

    public void add(Product p) {
        p.setId(autoId++);
        data.add(p);
    }

    public void delete(int id) {
        data.removeIf(x -> x.getId() == id);
    }
}