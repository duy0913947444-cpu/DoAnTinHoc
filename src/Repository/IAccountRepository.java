package Repository;

import Entity.Account;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public interface IAccountRepository{

    LinkedHashMap<String, Account> findAll();

    void save(Account account);

    Account findByName(String name);

    boolean deleteByName(String userName);
}
