package passoff.server.dataaccess.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import datamodel.AuthData;
import server.dataaccess.auth.AuthDao;

public abstract class AbstractAuthDaoTest {
    protected AuthDao authDao;

    @BeforeEach
    public void setup() {
        authDao = createAuthDao();
        seedData();
    }

    protected abstract AuthDao createAuthDao();

    protected void seedData() {
        authDao.addAuth(new AuthData(1, "tkn_1"));
        authDao.addAuth(new AuthData(2, "tkn_2"));
    }

    @Test 
    @DisplayName("Get Auth with Match")
    public void getAuth() {
        AuthData auth = authDao.getAuth("tkn_1");
        assertNotNull(auth);
        assertEquals(auth.userId(), 1);
    }

    @Test
    @DisplayName("Get Auth - Returns Null on Missing") 
    public void getMissingAuth() {
        assertNull(authDao.getAuth("tkn_invalid"));
    }

    @Test
    @DisplayName("Add Auth")
    public void addAuth() {
        authDao.addAuth(new AuthData(3, "tkn_3"));
        AuthData auth = authDao.getAuth("tkn_3");
        assertNotNull(auth);
        assertEquals(auth.userId(), 3);
    }
}
