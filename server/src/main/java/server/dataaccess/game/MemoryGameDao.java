package server.dataaccess.game;

import java.util.HashMap;
import java.util.Map;

import datamodel.GameData;
import server.dataaccess.exceptions.DataAccessException;

public class MemoryGameDao implements GameDao {
    private final Map<Integer, GameData> store = new HashMap<>();
    int nextId = 1;

    @Override
    public GameData getGame(int gameId) {
        return store.get(gameId);
    }

    @Override
    public GameData addGame(GameData draft) throws DataAccessException {
        if (draft.id() != null) throw new DataAccessException("DAO should manage the id");

        GameData game = new GameData(
            nextId++,
            draft.gameName(),
            draft.whitePlayer(),
            draft.blackPlayer(),
            draft.gameJson()
        );
        store.put(game.id(), game);
        return game;
    }
}
