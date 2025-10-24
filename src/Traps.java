import java.io.Serializable;
import java.util.Date;
import java.util.Random;

public class Traps extends Entity {
    int x;
    int y;
    transient Random random = new Random(new Date().getTime());
    public Traps(int x , int y ,  String Tag, boolean Destroyable){
        super(Tag , Destroyable);
        this.x = x;
        this.y = y;

    }
    @Override
    public String toString() {
        return Tag;
    }
}
