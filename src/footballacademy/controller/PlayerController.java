
package footballacademy.controller;

import footballacademy.model.Player;
import footballacademy.model.PlayerRepository;

import java.util.ArrayList;
import java.util.List;

public class PlayerController {

    private PlayerRepository repository;

    public PlayerController() {
        repository = new PlayerRepository();
    }

    public boolean addPlayer(Player player) {

        if (player == null) {
            return false;
        }

        if (player.getPlayerId() <= 0) {
            return false;
        }

        if (player.getPlayerName() == null
                || player.getPlayerName().trim().isEmpty()) {
            return false;
        }

        if (player.getAge() < 5 || player.getAge() > 60) {
            return false;
        }

        if (player.getGender() == null
                || player.getGender().trim().isEmpty()) {
            return false;
        }

        if (player.getContactNumber() == null
                || !player.getContactNumber().matches("[0-9]{7,15}")) {
            return false;
        }

        return repository.addPlayer(player);
    }

    public List<Player> getAllPlayers() {
        return repository.getAllPlayers();
    }

    public Player searchPlayer(int playerId) {
        return repository.findPlayerById(playerId);
    }

    public boolean updatePlayer(int playerId, Player updatedPlayer) {

        if (updatedPlayer == null) {
            return false;
        }

        if (updatedPlayer.getPlayerName() == null
                || updatedPlayer.getPlayerName().trim().isEmpty()) {
            return false;
        }

        if (updatedPlayer.getAge() < 5 || updatedPlayer.getAge() > 60) {
            return false;
        }

        if (updatedPlayer.getGender() == null
                || updatedPlayer.getGender().trim().isEmpty()) {
            return false;
        }

        if (updatedPlayer.getContactNumber() == null
                || !updatedPlayer.getContactNumber().matches("[0-9]{7,15}")) {
            return false;
        }

        return repository.updatePlayer(playerId, updatedPlayer);
    }

    public boolean deletePlayer(int playerId) {
        return repository.deletePlayer(playerId);
    }

    public int getTotalPlayers() {
        return repository.getPlayerCount();
    }

    public List<Player> getRecentPlayers() {
        return new ArrayList<>(repository.getRecentPlayers());
    }

    public boolean hasPlayers() {
        return !repository.isEmpty();
    }

    public void clearAllPlayers() {
        repository.clearPlayers();
    }
}
