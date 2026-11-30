package server.dataaccess.game;

import datamodel.GameData;
import server.dataaccess.exceptions.DataAccessException;

public interface GameDao {
    public GameData getGame(int gameId);
    public GameData addGame(GameData draft) throws DataAccessException;
}
