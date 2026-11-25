package passoff.server.dataaccess.auth;

import server.dataaccess.auth.AuthDao;
import server.dataaccess.auth.MemoryAuthDao;

public class MemoryAuthDaoTest extends AbstractAuthDaoTest {
    @Override
    protected AuthDao createAuthDao() {
        return new MemoryAuthDao();
    }
}
