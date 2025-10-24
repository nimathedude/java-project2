import java.util.Date;
import java.util.Random;

public class HPBlocks extends Entity{
    int x;
    int y;
    public HPBlocks( int x, int y, String Tag, boolean Destroyable) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return Tag;
    }

}