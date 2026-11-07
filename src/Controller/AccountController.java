package Controller;

import DTO.AccountDTO;
import DTO.CurrentUser;
import Entity.Account;
import Service.IAccountService;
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

    public CurrentUser login(String userName, String password) {
        return accountServiceImpl.login(userName, password);
    }

    public boolean changePassword(String name, String oldPassword, String newPassword) {
        return accountServiceImpl.changePassword(name, oldPassword, newPassword);
    }
}
