package Module_2.Week_2.ClassesAndObjects.Task11;

public class Club{
    String name;
    String country;
    int ratingPoints;
    Player[]players;

    public Club(String name, String country, int ratingPoints, Player[] players) {
        this.name = name;
        this.country = country;
        this.ratingPoints = ratingPoints;
        this.players = players;
    }

    public Club() {
    }
}

