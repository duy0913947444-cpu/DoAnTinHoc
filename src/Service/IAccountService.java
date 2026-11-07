package Service;

import DTO.AccountDTO;
import DTO.CurrentUser;
import Entity.Account;

import java.util.ArrayList;
import java.util.List;

public interface IAccountService {
    ArrayList<AccountDTO> findAll();

    int createAccount(List<Account> accounts);

    AccountDTO findByName(String name);

    boolean changePassword(String name, String oldPassword, String newPassword);

    boolean resetPassword(String name);

    boolean unlock(String name);

    boolean deleteByName(String userName);

    CurrentUser login(String userName, String password);
}
