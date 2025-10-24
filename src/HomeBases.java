import java.io.Serializable;

public class HomeBases extends Entity {
    int x;
    int y;
    public HomeBases(String Tag, boolean Destroyable , int x , int y) {

        super(Tag, Destroyable);
        this.x=x;
        this.y=y;
    }
}
