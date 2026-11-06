package Controller;

import DTO.AccountDTO;
import Entity.Account;
import Request.AccountRequest;
import Service.IAccountService;
import Service.Impl.AccountServiceImpl;
import java.util.ArrayList;
import java.util.List;

public class AccountController {
    private final IAccountService accountServiceImpl;

    public AccountController(IAccountService accountServiceImpl) {
        this.accountServiceImpl = accountServiceImpl;
    }

    public ArrayList<AccountDTO> findAll(){
        return accountServiceImpl.findAll();
    }

    public AccountDTO findByName(String name){
        return accountServiceImpl.findByName(name);
    }

    public void createAccount(List<Account> accounts){
        accountServiceImpl.createAccount(accounts);
    }

    public void update(AccountRequest accountRequest){
        accountServiceImpl.updateAccount(accountRequest);
    }

    public boolean deleteByName(String userName){
        return accountServiceImpl.deleteByName(userName);
    }
}
