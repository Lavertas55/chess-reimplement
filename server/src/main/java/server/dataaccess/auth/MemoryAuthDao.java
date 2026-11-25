package server.dataaccess.auth;

import java.util.HashMap;
import java.util.Map;

import datamodel.AuthData;

public class MemoryAuthDao implements AuthDao {
    private final Map<String, AuthData> store = new HashMap<>();

    @Override
    public AuthData getAuth(String authToken) {
        return store.get(authToken);
    }

    @Override
    public void addAuth(AuthData auth) {
        store.put(auth.authToken(), auth);
    }
}
