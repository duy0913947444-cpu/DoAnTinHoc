package Service.Impl;

import DTO.AccountDTO;
import Entity.Account;
import Repository.IAccountRepository;
import Request.AccountRequest;
import Service.IAccountService;
import Utils.GeneratePasswordUtil;
import Utils.Validate;

import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AccountServiceImpl implements IAccountService {

    private final IAccountRepository accountRepositoryImpl;

    public AccountServiceImpl(IAccountRepository accountRepositoryImpl) {
        this.accountRepositoryImpl = accountRepositoryImpl;
    }

    @Override
    public ArrayList<AccountDTO> findAll() {
        ArrayList<Account> accounts = accountRepositoryImpl.findAll();
        ArrayList<AccountDTO> result = new ArrayList<>();
        for (Account account: accounts){
            AccountDTO accountDTO = new AccountDTO(account.getName(), account.getRole(),
                    account.getStatus(), account.getFailedLoginAttempts());
            result.add(accountDTO);
        }
        return  result;
    }

    @Override
    public void createAccount(List<Account> accounts) {
        for(Account account: accounts){
            String salt = GeneratePasswordUtil.generateSalt();
            //create salt
            account.setSalt(salt);
            try {
                // hash pass
                String hashPass = GeneratePasswordUtil.hashPassword(account.getPassword(), salt);
                account.setPassword(hashPass);
            } catch (NoSuchAlgorithmException e) {
                System.out.println(e.getMessage());
            }

        }
        for (Account account: accounts){
            accountRepositoryImpl.save(account);
        }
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
    public void updateAccount(AccountRequest accountRequest) {
        if(Objects.isNull(accountRequest)) return;
        Account account = new Account();
        if(Objects.nonNull(accountRequest.getPassword())){
            String salt = GeneratePasswordUtil.generateSalt();
            String passwd = null;
            try {
                passwd = GeneratePasswordUtil.hashPassword(accountRequest.getPassword(), salt);
            } catch (NoSuchAlgorithmException e) {
                System.out.println(e.getMessage() + "\npasswd error!!");
            }
            //chi khi khong co error moi set passwd, neu co error de passwd ma dinh
            if(Objects.nonNull(passwd)){
                account.setSalt(salt);
                account.setPassword(passwd);
            }
        }
        if (Objects.nonNull(accountRequest.getFailedLoginAttempts())){
            if(accountRequest.getFailedLoginAttempts() > 5){
                account.setFailedLoginAttempts(5);
            }else{
                account.setFailedLoginAttempts(accountRequest.getFailedLoginAttempts());
            }
        }
        if (Objects.nonNull(accountRequest.getRole())){
            account.setRole(accountRequest.getRole());
        }
        if(Objects.nonNull(accountRequest.getStatus())){
            account.setStatus(accountRequest.getStatus());
        }
        accountRepositoryImpl.save(account);
    }

    @Override
    public boolean deleteByName(String userName) {
        if(Utils.Validate.isNullOrEmpty(userName)) return false;
        return accountRepositoryImpl.deleteByName(userName);
    }
}
