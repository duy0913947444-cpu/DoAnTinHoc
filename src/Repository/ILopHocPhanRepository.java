package Repository;

import Entity.LopHocPhan;

import java.util.List;

public interface ILopHocPhanRepository {
    List<LopHocPhan> findBySemesterID(String id);

    List<LopHocPhan> findAll();

    LopHocPhan findByID(String id);

    void save(LopHocPhan lopHocPhan);
    boolean deleteLopHocPhan(String id);
}
