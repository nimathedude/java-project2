import java.io.Serializable;
import java.util.Date;
import java.util.Random;

public class Treasure extends Entity {

    int x;
    int y;

    transient Random random = new Random(new Date().getTime());

    public Treasure( int x, int y, String Tag, boolean Destroyable) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
    }

    public void reSpawn(Object[][] Gametiles) {

        while (true) {
            int randomx = random.nextInt(0, 10);
            int randomy = random.nextInt(0, 10);
            if (Gametiles[randomx][randomy] == null) {
                Gametiles[randomx][randomy] = new Treasure(randomx, randomy, "TSR", false);
                Gametiles[y][x] = null;
                this.x = randomx;
                this.y = randomy;
                break;
            }
        }

    }
    @Override
    public String toString() {
        return Tag;
    }

}
