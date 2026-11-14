package Service;

import DTO.ClassStatisticDTO;
import DTO.CurrentUser;
import DTO.RegisterCourseDTO;
import DTO.TranscriptDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IRegisterCourseService {
    int register(String studentID, String lopHocPhanID);

    int cancel(String studentID, String lopHocPhanID);

    List<RegisterCourseDTO> findByStudentAndSemesterName(String studentID, String semesterName);

    List<RegisterCourseDTO> findByLopHocPhanID(String lopHocPhanID, CurrentUser currentUser);

    int updateScore(String studentID, String lopHocPhanID, BigDecimal diemChuyenCan, BigDecimal diemGiuaKy,
                    BigDecimal diemCuoiKy, CurrentUser currentUser);

    TranscriptDTO findTranscript(String studentID, String semesterName);

    int checkUpdateScore(String lopHocPhanID, CurrentUser currentUser);

    ClassStatisticDTO findStatistic(String lopHocPhanID, CurrentUser currentUser);
}
