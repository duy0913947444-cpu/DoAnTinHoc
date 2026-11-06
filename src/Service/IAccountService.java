package Service;

import DTO.AccountDTO;
import Entity.Account;
import Request.AccountRequest;

import java.util.ArrayList;
import java.util.List;

public interface IAccountService {
    ArrayList<AccountDTO> findAll();

    void createAccount(List<Account> accounts);

    AccountDTO findByName(String name);

    void updateAccount(AccountRequest accountRequest);

    boolean deleteByName(String userName);
}
