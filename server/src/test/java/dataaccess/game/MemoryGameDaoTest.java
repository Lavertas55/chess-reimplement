package dataaccess.game;

import dataaccess.game.GameDao;
import dataaccess.game.MemoryGameDao;

public class MemoryGameDaoTest extends AbstractGameDaoTest {
    @Override
    protected GameDao createGameDao() {
        return new MemoryGameDao();
    }
}
