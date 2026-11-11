import Controller.AccountController;
import Controller.FacultyController;
import Controller.LopSinhHoatController;
import Controller.StudentController;
import Repository.IAccountRepository;
import Repository.IFacultyRepository;
import Repository.ILopSinhHoatRepository;
import Repository.IStudentRepository;
import Repository.Impl.AccountRepositoryImpl;
import Repository.Impl.FacultyRepositoryImpl;
import Repository.Impl.LopSinhHoatRepositoryImpl;
import Repository.Impl.StudentRepositoryImpl;
import Service.IAccountService;
import Service.IFacultyService;
import Service.ILopSinhHoatService;
import Service.IStudentService;
import Service.Impl.AccountServiceImpl;
import Service.Impl.FacultyServiceImpl;
import Service.Impl.LopSinhHoatServiceImpl;
import Service.Impl.StudentServiceImpl;
import UI.Menu.LoginMenu;


public class Main {
    private static IAccountRepository accountRepository = new AccountRepositoryImpl();
    private static ILopSinhHoatRepository lopSinhHoatRepository = new LopSinhHoatRepositoryImpl();
    private static IFacultyRepository facultyRepository = new FacultyRepositoryImpl();
    private static IStudentRepository studentRepository = new StudentRepositoryImpl();

    private static IAccountService accountService = new AccountServiceImpl(accountRepository);
    private static IFacultyService facultyService = new FacultyServiceImpl(facultyRepository, lopSinhHoatRepository);
    private static ILopSinhHoatService lopSinhHoatService = new LopSinhHoatServiceImpl(lopSinhHoatRepository, facultyRepository, studentRepository);
    private static IStudentService studentService = new StudentServiceImpl(studentRepository, lopSinhHoatRepository, accountRepository, facultyRepository);

    private static AccountController accountController = new AccountController(accountService);
    private static FacultyController facultyController = new FacultyController(facultyService);
    private static LopSinhHoatController lopSinhHoatController = new LopSinhHoatController(lopSinhHoatService);
    private static StudentController studentController = new StudentController(studentService);

    public static void main(String[] args) {
        LoginMenu loginMenu = new LoginMenu(accountController, facultyController, lopSinhHoatController, studentController);
        loginMenu.manageMenu();
    }
}