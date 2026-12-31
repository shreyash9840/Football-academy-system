
package footballacademy.util;

import footballacademy.model.Player;
import java.util.ArrayList;
import java.util.List;

public class PlayerSearcher {

    public static List<Player> searchByName(
            List<Player> players, String name) {

        List<Player> results = new ArrayList<>();

        if (players == null || name == null || name.trim().isEmpty()) {
            return results;
        }

        String searchName = name.trim().toLowerCase();

        for (Player player : players) {

            if (player.getPlayerName() != null &&
                    player.getPlayerName().toLowerCase()
                            .contains(searchName)) {

                results.add(player);
            }
        }

        return results;
    }

    public static List<Player> searchByCategory(
            List<Player> players, String categoryName) {

        List<Player> results = new ArrayList<>();

        if (players == null || categoryName == null) {
            return results;
        }

        String searchCategory = categoryName.trim().toLowerCase();

        for (Player player : players) {

            if (player.getCategory() != null &&
                    player.getCategory().getCategoryName()
                            .toLowerCase().contains(searchCategory)) {

                results.add(player);
            }
        }

        return results;
    }

    public static List<Player> searchByAge(
            List<Player> players, int age) {

        List<Player> results = new ArrayList<>();

        if (players == null) {
            return results;
        }

        for (Player player : players) {

            if (player.getAge() == age) {
                results.add(player);
            }
        }

        return results;
    }

    public static Player binarySearchById(
            List<Player> players, int playerId) {

        if (players == null || players.isEmpty()) {
            return null;
        }

        int low = 0;
        int high = players.size() - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int currentId = players.get(mid).getPlayerId();

            if (currentId == playerId) {
                return players.get(mid);
            }

            if (currentId < playerId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }
}

