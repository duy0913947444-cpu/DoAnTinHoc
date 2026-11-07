package Repository.Impl;

import Entity.Account;
import Repository.IAccountRepository;
import Enums.Role;
import Enums.Status;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class AccountRepositoryImpl extends CsvTemplate<Account> implements IAccountRepository {
    private LinkedHashMap<String, Account> accounts = readAll();

    public AccountRepositoryImpl(){
        super(new Path().getAccountPath(), new Header().getAccountHeader());
    }
    @Override
    protected Account toObject(String[] cols) {
        Account account = new Account();
        account.setName(cols[0]);
        account.setPassword(cols[1]);
        account.setSalt(cols[2]);
        account.setRole(Role.valueOf(cols[3]));
        account.setStatus(Status.valueOf(cols[4]));
        account.setFailedLoginAttempts(Integer.parseInt(cols[5]));
        return account;
    }

    @Override
    protected String[] toCols(Account entity) {
        String[] cols = new String[6];
        cols[0] = entity.getName();
        cols[1] = entity.getPassword();
        cols[2] = entity.getSalt();
        cols[3] = entity.getRole().toString();
        cols[4] = entity.getStatus().toString();
        cols[5] = entity.getFailedLoginAttempts().toString();
        return cols;
    }

    public LinkedHashMap<String, Account> findAll() {
        return this.accounts;
    }

    @Override
    public void save(Account account) {
        boolean isUpdate = false;

        if(this.accounts.containsKey(account.getName())){
            accounts.replace(account.getName(), account);
            isUpdate = true;
        }

        if (!isUpdate){
            accounts.put(account.getName() ,account);
        }
        writeAll(accounts);
    }

    @Override
    public Account findByName(String name) {
        return this.accounts.get(name);
    }

    //I'll do it later
    @Override
    public boolean deleteByName(String userName) {
//        for (int i = 0; i < this.accounts.size(); i++){
//            if(userName.equalsIgnoreCase(this.accounts.get(i).getName())){
//                this.accounts.remove(i);
//                writeAll(this.accounts);
//                return true;
//            }
//        }
        return false;
    }


}
