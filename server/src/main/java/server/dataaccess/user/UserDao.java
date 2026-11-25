package server.dataaccess.user;

import datamodel.UserData;
import server.dataaccess.exceptions.DataAccessException;

public interface UserDao {
    public UserData getUser(int id);
    public int addUser(UserData user);
    public void addUser(int id, UserData user) throws DataAccessException;
}
