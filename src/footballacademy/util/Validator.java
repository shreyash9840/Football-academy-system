
package footballacademy.util;

import footballacademy.model.Category;
import footballacademy.model.Player;

import java.util.List;

public class Validator {

    private Validator() {
    }

    public static boolean isValidPlayerId(int playerId) {
        return playerId > 0;
    }

    public static boolean isValidName(String name) {
        return name != null
                && !name.trim().isEmpty()
                && name.trim().length() >= 2
                && name.trim().matches("[a-zA-Z ]+");
    }

    public static boolean isValidAge(int age) {
        return age >= 5 && age <= 60;
    }

    public static boolean isValidGender(String gender) {
        return gender != null &&
                (gender.equalsIgnoreCase("Male")
                || gender.equalsIgnoreCase("Female")
                || gender.equalsIgnoreCase("Other"));
    }

    public static boolean isValidContactNumber(String contact) {
        return contact != null &&
                contact.matches("[0-9]{7,15}");
    }

    public static boolean isValidCategory(Category category) {
        return category != null
                && category.getCategoryId() > 0
                && category.getCategoryName() != null
                && !category.getCategoryName().trim().isEmpty();
    }

    public static boolean isUniquePlayerId(
            List<Player> players, int playerId) {

        if (players == null) {
            return true;
        }

        for (Player player : players) {
            if (player.getPlayerId() == playerId) {
                return false;
            }
        }

        return true;
    }

    public static boolean isUniqueCategory(
            List<Category> categories, String categoryName) {

        if (categories == null || categoryName == null
                || categoryName.trim().isEmpty()) {
            return false;
        }

        for (Category category : categories) {
            if (category.getCategoryName()
                    .equalsIgnoreCase(categoryName.trim())) {
                return false;
            }
        }

        return true;
    }

    public static boolean isValidPlayer(Player player) {

        if (player == null) {
            return false;
        }

        return isValidPlayerId(player.getPlayerId())
                && isValidName(player.getPlayerName())
                && isValidAge(player.getAge())
                && isValidGender(player.getGender())
                && isValidContactNumber(player.getContactNumber());
    }
}

