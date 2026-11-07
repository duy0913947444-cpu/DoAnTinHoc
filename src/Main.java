import Controller.AccountController;
import Controller.FacultyController;
import Repository.IAccountRepository;
import Repository.IFacultyRepository;
import Repository.Impl.AccountRepositoryImpl;
import Repository.Impl.FacultyRepositoryImpl;
import Service.IAccountService;
import Service.IFacultyService;
import Service.Impl.AccountServiceImpl;
import Service.Impl.FacultyServiceImpl;
import UI.Menu.LoginMenu;


public class Main {
    private static IAccountRepository accountRepository = new AccountRepositoryImpl();
    private static IAccountService accountService = new AccountServiceImpl(accountRepository);
    private static AccountController accountController = new AccountController(accountService);

    private static IFacultyRepository facultyRepository = new FacultyRepositoryImpl();
    private static IFacultyService facultyService = new FacultyServiceImpl(facultyRepository);
    private static FacultyController facultyController = new FacultyController(facultyService);


    public static void main(String[] args) {
//        List<String[]> rows = new ArrayList<>();
//        for (Faculty faculty : facultyController.findAll()) {
//            rows.add(new String[]{faculty.getId() ,faculty.getName()});
//        }
//        TablePrinter.print(new String[]{"Mã khoa", "Tên khoa"}, rows);
        LoginMenu loginMenu = new LoginMenu(accountController);
        loginMenu.manageMenu();
    }
}