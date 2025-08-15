package model;

import java.util.List;

public interface SinhVienDAO {
    void insert(SinhVien sv);
    void update(SinhVien sv);
    void delete(int id);
    SinhVien getById(int id);
    List<SinhVien> getAll();
    List<SinhVien> searchByName(String keyword);
}
