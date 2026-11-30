package passoff.server.dataaccess.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import datamodel.GameData;
import server.dataaccess.exceptions.DataAccessException;
import server.dataaccess.game.GameDao;

public abstract class AbstractGameDaoTest {
    protected GameDao gameDao;

    @BeforeEach
    public void setup() throws DataAccessException {
        gameDao = createGameDao();
        seedData();
    }

    protected abstract GameDao createGameDao();

    protected void seedData() throws DataAccessException {
        gameDao.addGame(new GameData(null, "g1", 1, 1, "game"));
        gameDao.addGame(new GameData(null, "g2", 2, 2, "game"));
    }

    @Test 
    @DisplayName("Get Game with Match")
    public void getGame() {
        GameData game = gameDao.getGame(1);
        assertNotNull(game);
        assertEquals(game.gameName(), "g1");
    }

    @Test 
    @DisplayName("Get Game - Returns Null on Missing")
    public void getMissingGame() {
        assertNull(gameDao.getGame(3));
    }

    @Test
    @DisplayName("Add Game")
    public void addGame() throws DataAccessException {
        gameDao.addGame(new GameData(null, "g3", 1, 2, "game"));
        GameData game = gameDao.getGame(3);
        assertNotNull(game);
        assertEquals(game.gameName(), "g3");
    }
}
