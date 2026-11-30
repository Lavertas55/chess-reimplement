package dataaccess.auth;

import dataaccess.auth.AuthDao;
import dataaccess.auth.MemoryAuthDao;

public class MemoryAuthDaoTest extends AbstractAuthDaoTest {
    @Override
    protected AuthDao createAuthDao() {
        return new MemoryAuthDao();
    }
}
