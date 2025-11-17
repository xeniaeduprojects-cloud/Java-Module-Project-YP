import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Race {
    private final List<Auto> autos;

    public Race(List<Auto> autos) {
        this.autos = autos;
    }

    public Auto getWinner() {
        return Collections.max(autos, Comparator.comparingInt(Auto::speed));
    }
}
