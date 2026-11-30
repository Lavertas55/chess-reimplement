package passoff.server.dataaccess.game;

import server.dataaccess.game.GameDao;
import server.dataaccess.game.MemoryGameDao;

public class MemoryGameDaoTest extends AbstractGameDaoTest {
    @Override
    protected GameDao createGameDao() {
        return new MemoryGameDao();
    }
}
