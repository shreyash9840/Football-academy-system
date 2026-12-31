package footballacademy.model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class PlayerRepository {

    private ArrayList<Player> players;

    private Queue<Player> recentPlayers;

    private Stack<Player> playerStack;

    public PlayerRepository() {
        players = new ArrayList<>();
        recentPlayers = new LinkedList<>();
        playerStack = new Stack<>();
    }

    public boolean addPlayer(Player player) {

        if (player == null || findPlayerById(player.getPlayerId()) != null) {
            return false;
        }

        players.add(player);

        recentPlayers.offer(player);

        if (recentPlayers.size() > 5) {
            recentPlayers.poll();
        }

        playerStack.push(player);

        if (playerStack.size() > 5) {
            playerStack.remove(0);
        }

        return true;
    }

    public ArrayList<Player> getAllPlayers() {
        return new ArrayList<>(players);
    }

    public Player findPlayerById(int playerId) {

        for (Player player : players) {
            if (player.getPlayerId() == playerId) {
                return player;
            }
        }

        return null;
    }

    public boolean updatePlayer(int playerId, Player updatedPlayer) {

        if (updatedPlayer == null) {
            return false;
        }

        for (int i = 0; i < players.size(); i++) {

            if (players.get(i).getPlayerId() == playerId) {

                updatedPlayer.setPlayerId(playerId);
                players.set(i, updatedPlayer);

                return true;
            }
        }

        return false;
    }

    public boolean deletePlayer(int playerId) {

        Player player = findPlayerById(playerId);

        if (player == null) {
            return false;
        }

        players.remove(player);
        recentPlayers.remove(player);
        playerStack.remove(player);

        return true;
    }

    public Queue<Player> getRecentPlayers() {
        return new LinkedList<>(recentPlayers);
    }

    public Stack<Player> getRecentPlayersStack() {
        Stack<Player> copy = new Stack<>();
        copy.addAll(playerStack);
        return copy;
    }

    public int getPlayerCount() {
        return players.size();
    }

    public boolean isEmpty() {
        return players.isEmpty();
    }

    public void clearPlayers() {
        players.clear();
        recentPlayers.clear();
        playerStack.clear();
    }
}