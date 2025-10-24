import java.io.Serializable;

public class Portal extends Entity {
    public int x1;
    public int y1;
    public int x2;
    public int y2;

    public Portal( int y1 , int x1 , int y2, int x2 , String Tag, boolean Destroyable) {

        super(Tag, Destroyable);
        this.x1=x1;
        this.y1=y1;
        this.x2=x2;
        this.y2=y2;
    }

    @Override
    public String toString() {
        return Tag;
    }
}
