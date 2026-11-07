package Service.Impl;

import DTO.AccountDTO;
import DTO.CurrentUser;
import Entity.Account;
import Enums.Role;
import Enums.Status;
import Repository.IAccountRepository;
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

    public AccountServiceImpl(IAccountRepository accountRepositoryImpl) {
        this.accountRepositoryImpl = accountRepositoryImpl;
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

    @Override
    public boolean resetPassword(String name) {
        return false;
    }

    @Override
    public boolean unlock(String name) {
        return false;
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
