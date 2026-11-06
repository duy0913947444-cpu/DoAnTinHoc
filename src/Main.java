import Controller.AccountController;
import Controller.FacultyController;
import DTO.FacultyDTO;
import Entity.Account;
import Repository.IAccountRepository;
import Repository.IFacultyRepository;
import Repository.Impl.AccountRepositoryImpl;
import Repository.Impl.FacultyRepositoryImpl;
import Service.IAccountService;
import Service.IFacultyService;
import Service.Impl.AccountServiceImpl;
import Service.Impl.FacultyServiceImpl;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static IAccountRepository accountRepository = new AccountRepositoryImpl();
    private static IAccountService accountService = new AccountServiceImpl(accountRepository);
    private static AccountController accountController = new AccountController(accountService);

    private static IFacultyRepository facultyRepository = new FacultyRepositoryImpl();
    private static IFacultyService facultyService = new FacultyServiceImpl(facultyRepository);
    private static FacultyController facultyController = new FacultyController(facultyService);


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (FacultyDTO facultyDTO: facultyController.findAll()){
            System.out.println(facultyDTO);
        }
        System.out.println("//----------------------------------------//\nfind by name: ");
        String subString = sc.nextLine();
        for (FacultyDTO facultyDTO: facultyController.findByName(subString)){
            System.out.println(facultyDTO);
        }
    }
}