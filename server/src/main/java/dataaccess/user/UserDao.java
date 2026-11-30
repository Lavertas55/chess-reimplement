package dataaccess.user;

import dataaccess.exceptions.DataAccessException;
import datamodel.UserData;

public interface UserDao {
    public UserData getUser(int id);
    public int addUser(UserData user);
    public void addUser(int id, UserData user) throws DataAccessException;
}
