import Controller.*;
import Repository.*;
import Repository.Impl.*;
import Service.*;
import Service.Impl.*;
import UI.Menu.LoginMenu;


public class Main {
    private static final IAccountRepository accountRepository = new AccountRepositoryImpl();
    private static final ILopSinhHoatRepository lopSinhHoatRepository = new LopSinhHoatRepositoryImpl();
    private static final IFacultyRepository facultyRepository = new FacultyRepositoryImpl();
    private static final IStudentRepository studentRepository = new StudentRepositoryImpl();
    private static final ILecturerRepository lecturerRepository = new LecturerRepositoryImpl();
    private static final ISubjectRepository subjectRepository = new SubjectRepositoryImpl();

    private static final IAccountService accountService = new AccountServiceImpl(accountRepository);
    private static final IFacultyService facultyService = new FacultyServiceImpl(facultyRepository,
            lopSinhHoatRepository, lecturerRepository,subjectRepository);
    private static final ILopSinhHoatService lopSinhHoatService = new LopSinhHoatServiceImpl(lopSinhHoatRepository,
            facultyRepository, studentRepository);
    private static final IStudentService studentService = new StudentServiceImpl(studentRepository,
            lopSinhHoatRepository, accountRepository, facultyRepository);
    private static final ILecturerService lecturerService = new LecturerServiceImpl(lecturerRepository,
            facultyRepository,accountRepository);
    private static final ISubjectService subjectService = new SubjectServiceImpl(subjectRepository,
            facultyRepository);

    private static final AccountController accountController = new AccountController(accountService);
    private static final FacultyController facultyController = new FacultyController(facultyService);
    private static final LopSinhHoatController lopSinhHoatController = new LopSinhHoatController(lopSinhHoatService);
    private static final StudentController studentController = new StudentController(studentService);
    private static final LecturerController lecturerController = new LecturerController(lecturerService);
    private static final SubjectController subjectController = new SubjectController(subjectService);

    public static void main(String[] args) {
        LoginMenu loginMenu = new LoginMenu(accountController, facultyController, lopSinhHoatController,
                studentController,lecturerController, subjectController);
        loginMenu.manageMenu();
    }
}