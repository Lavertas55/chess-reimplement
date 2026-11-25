package server.dataaccess.auth;

import datamodel.AuthData;

public interface AuthDao {
    public AuthData getAuth(String authToken);
    public void addAuth(AuthData auth);
}
