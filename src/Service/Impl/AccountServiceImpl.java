package Service.Impl;

import DTO.AccountDTO;
import DTO.CurrentUser;
import Entity.Account;
import Entity.Lecturer;
import Entity.Student;
import Enums.PersonStatus;
import Enums.Role;
import Enums.Status;
import Repository.IAccountRepository;
import Repository.ILecturerRepository;
import Repository.IStudentRepository;
import Service.IAccountService;
import Utils.GeneratePasswordUtil;
import Utils.Validate;

import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public class AccountServiceImpl implements IAccountService {

    private final IAccountRepository accountRepositoryImpl;
    private final IStudentRepository studentRepository;
    private final ILecturerRepository lecturerRepository;

    public AccountServiceImpl(IAccountRepository accountRepositoryImpl, IStudentRepository studentRepository,
                              ILecturerRepository lecturerRepository) {
        this.accountRepositoryImpl = accountRepositoryImpl;
        this.studentRepository = studentRepository;
        this.lecturerRepository = lecturerRepository;
    }

    @Override
    public ArrayList<AccountDTO> findAll() {
        LinkedHashMap<String, Account> accounts = accountRepositoryImpl.findAll();
        ArrayList<AccountDTO> result = new ArrayList<>();
        for (Account account: accounts.values()){
            AccountDTO accountDTO = new AccountDTO(account.getName(), account.getRole(),
                    account.getStatus(), account.getFailedLoginAttempts());
            result.add(accountDTO);
        }
        return  result;
    }

    @Override
    public int createAccount(List<Account> accounts) {
        int amountOfError = 0;
        LinkedHashMap<String, Account> accountLinkedHashMap = accountRepositoryImpl.findAll();
        List<Account> accountsSave = new ArrayList<>();
        for(Account account: accounts){
            if(Validate.isNullOrEmpty(account.getName()) || Validate.isNullOrEmpty(account.getPassword())){
                ++amountOfError;
                continue;
            }
            if(accountLinkedHashMap.containsKey(account.getName())){
                ++amountOfError;
                continue;
            }
            String salt = GeneratePasswordUtil.generateSalt();
            //create salt
            account.setSalt(salt);
            // hash pass
            String hashPass = GeneratePasswordUtil.hashPassword(account.getPassword(), salt);
            account.setPassword(hashPass);
            accountsSave.add(account);
        }
        for (Account account: accountsSave){
            accountRepositoryImpl.save(account);
        }
        return amountOfError;
    }

    @Override
    public AccountDTO findByName(String name) {
        if(Validate.isNullOrEmpty(name)){
            return null;
        }
        Account account = accountRepositoryImpl.findByName(name);
        if (Objects.isNull(account)) return null;
        return new AccountDTO(account.getName(), account.getRole(),
                account.getStatus(), account.getFailedLoginAttempts());
    }

    @Override
    public boolean changePassword(String name, String oldPassword, String newPassword) {
        Account account = accountRepositoryImpl.findByName(name);

        if (Objects.isNull(account)) return false;
        if (Validate.isNullOrEmpty(newPassword) || newPassword.length() < 6) return false;

        String hashOldPass = GeneratePasswordUtil.hashPassword(oldPassword, account.getSalt());
        if(!account.getPassword().equals(hashOldPass)){
            return false;
        }
        String newSalt = GeneratePasswordUtil.generateSalt();
        account.setPassword(GeneratePasswordUtil.hashPassword(newPassword, newSalt));
        account.setSalt(newSalt);
        accountRepositoryImpl.save(account);
        return true;
    }

    //Đặt lại mật khẩu về mặc định là tên đăng nhập, kèm salt mới
    @Override
    public boolean resetPassword(String name) {
        Account account = accountRepositoryImpl.findByName(name);
        if (Objects.isNull(account)) return false;

        String salt = GeneratePasswordUtil.generateSalt();
        account.setSalt(salt);
        account.setPassword(GeneratePasswordUtil.hashPassword(account.getName(), salt));
        accountRepositoryImpl.save(account);
        return true;
    }

    //1 không tìm thấy, 2 sinh viên hoặc giảng viên đã xóa mềm, 3 thành công
    @Override
    public int unlock(String name) {
        Account account = accountRepositoryImpl.findByName(name);
        if (Objects.isNull(account)) return 1;

        if (Role.SINH_VIEN.equals(account.getRole())){
            Student student = studentRepository.findByID(name);
            if (Objects.nonNull(student) && PersonStatus.DA_XOA.equals(student.getPersonStatus())) return 2;
        }
        if (Role.GIANG_VIEN.equals(account.getRole())){
            Lecturer lecturer = lecturerRepository.findByID(name);
            if (Objects.nonNull(lecturer) && PersonStatus.DA_XOA.equals(lecturer.getStatus())) return 2;
        }

        account.setStatus(Status.HOAT_DONG);
        account.setFailedLoginAttempts(0);
        accountRepositoryImpl.save(account);
        return 3;
    }


    @Override
    public boolean deleteByName(String userName) {
        return false;
    }

    @Override
    public CurrentUser login(String userName, String password) {
        if (Validate.isNullOrEmpty(userName) || Validate.isNullOrEmpty(password)) return null;

        Account account = accountRepositoryImpl.findByName(userName);
        if (Objects.isNull(account)) return null;

        if (Status.BI_KHOA.equals(account.getStatus())){
            return null;
        }
        String hashPass = null;
        hashPass = GeneratePasswordUtil.hashPassword(password, account.getSalt());
        if(Objects.isNull(hashPass)){
            return null;
        }

        if(hashPass.equals(account.getPassword())){
            account.setFailedLoginAttempts(0);
            accountRepositoryImpl.save(account);
            return new CurrentUser(account.getName(), account.getRole());
        }
        //Nhap sai 5 lan khoa account
        if (!Role.ADMIN.equals(account.getRole())) {
            account.setFailedLoginAttempts(account.getFailedLoginAttempts() + 1);
            if (account.getFailedLoginAttempts() >= 5) {
                account.setStatus(Status.BI_KHOA);
            }
        }
        accountRepositoryImpl.save(account);
        return null;
    }
}
