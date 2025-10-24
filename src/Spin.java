import java.io.Serializable;
import java.util.Date;
import java.util.Random;

public class Spin extends Entity {
    int x;
    int y;
    transient Random random = new Random(new Date().getTime());




    public Spin(int x , int y , String Tag , boolean Destroyable){
        super(Tag , Destroyable);
        this.x = x;
        this.y = y;
    }
    public void reSpawn(Object[][] Gametiles) {

        while (true) {
            int randomx = random.nextInt(0, 10);
            int randomy = random.nextInt(0, 10);
            if (Gametiles[randomy][randomx] == null) {
                Gametiles[randomy][randomx] = new Spin(randomx, randomy, "SPN", false);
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
