
package footballacademy.model;

public class Player {

    private int playerId;
    private String playerName;
    private int age;
    private String gender;
    private String contactNumber;
    private Category category;


    public Player() {
    }

    public Player(int playerId, String playerName, int age,
                  String gender, String contactNumber, Category category) {

        this.playerId = playerId;
        this.playerName = playerName;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.category = category;
    }


    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Player ID: " + playerId +
               "\nPlayer Name: " + playerName +
               "\nAge: " + age +
               "\nGender: " + gender +
               "\nContact Number: " + contactNumber +
               "\nCategory: " +
               (category != null ? category.getCategoryName() : "Not Assigned");
    }
}

