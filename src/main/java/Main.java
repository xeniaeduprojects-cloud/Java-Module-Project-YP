import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int NUMBER_OF_AUTOS = 3;

    public static void main(String[] args) {
        List<Auto> autos = new ArrayList<>();
        for (int i = 0; i < NUMBER_OF_AUTOS; i++) {
            autos.add(Utils.getUserAuto(i + 1));
        }

        Race race = new Race(autos);
        Utils.announceWinner(race.getWinner());
    }
}