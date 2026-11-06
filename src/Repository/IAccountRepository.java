package Repository;

import Entity.Account;

import java.util.ArrayList;

public interface IAccountRepository{

    ArrayList<Account> findAll();

    void save(Account account);

    Account findByName(String name);

    boolean deleteByName(String userName);
}
