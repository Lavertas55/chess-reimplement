package dataaccess.game;

import dataaccess.exceptions.DataAccessException;
import datamodel.GameData;

public interface GameDao {
    public GameData getGame(int gameId);
    public GameData addGame(GameData draft) throws DataAccessException;
}
