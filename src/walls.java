import java.io.Serializable;
import java.util.Date;
import java.util.Random;

public class walls extends Entity {

    transient Random random = new Random(new Date().getTime());

    private int x;
    private int y;

    public walls(int x , int y ,  String Tag, boolean Destroyable){
        super(Tag , Destroyable);
        this.x = x;
        this.y = y;

    }

    @Override
    public String toString() {
        return Tag;
    }

}
