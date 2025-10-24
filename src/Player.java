import java.util.Date;
import java.util.Random;
import java.util.Scanner;

public class Player extends Entity {
    transient Scanner input = new Scanner(System.in);
    int home_x;
    int home_y;
    private int x;
    private int y;
    private int score;
    private int HP;
    private int LongJumpCount;
    private int DestructionCount;
    private int SpawnTrapCount;
    private String LastTurnAction;
    private boolean teleported = false;



    public Player(int x, int y, String Tag, boolean Destroyable, int score, int HP, int LongJumpCount, int DestructionCount, int SpawnTrapCount , int home_x , int home_y) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
        this.score = score;
        this.HP = HP;
        this.LongJumpCount = LongJumpCount;
        this.DestructionCount = DestructionCount;
        this.SpawnTrapCount = SpawnTrapCount;
        this.home_x=home_x;
        this.home_y=home_y;
    }


    public String getLastTurnAction() {
        if(LastTurnAction==null) return "Game has just Started.";
        else return LastTurnAction;
    }

    public void setLastTurnAction(String lastTurnAction) {
        LastTurnAction = lastTurnAction;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public int getLongJumpCount() {
        return LongJumpCount;
    }

    public void setLongJumpCount(int longJumpCount) {
        LongJumpCount = longJumpCount;
    }

    public int getDestructionCount() {
        return DestructionCount;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setDestructionCount(int destructionCount) {
        DestructionCount = destructionCount;
    }

    public int getSpawnTrapCount() {
        return SpawnTrapCount;
    }

    public void setSpawnTrapCount(int spawnTrapCount) {
        SpawnTrapCount = spawnTrapCount;
    }

    public String getAbilities() {
        return "Destruction: " + getDestructionCount() + " | Long Jump: " + getLongJumpCount() + " | Spawn Trap: " + getSpawnTrapCount();
    }



//||||||||||||||||||||||||||||||||||||||||MEOW||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||


    transient Random random = new Random(new Date().getTime());
    public void Move(Object[][] Gametiles, String DirectionKey , Player EnemyPlayer) {
        switch (DirectionKey) {
            case "A": // left
                try {
                    if (Gametiles[y][x - 1] == null) {
                        Gametiles[y][x - 1] = this;
                        Gametiles[y][x] = null;
                        x -= 1;
                        setLastTurnAction(this + " moved from [" + y + "][" + (x + 1) + "] to [" + y + "][" + x + "].");
                    } else if (Gametiles[y][x - 1] instanceof Treasure) {
                        score += 10;
                        ((Treasure) Gametiles[y][x - 1]).reSpawn(Gametiles);
                        Gametiles[y][x - 1] = this;
                        Gametiles[y][x] = null;
                        x -= 1;
                        setLastTurnAction(this + " moved from [" + y + "][" + (x + 1) + "] to [" + y + "][" + x + "] picked up treasure and obtained +10 Scores. ");
                    } else if (Gametiles[y][x - 1] instanceof walls) {
                        System.out.println("you cannot move into a wall");
                        setLastTurnAction(this + " tried to walk into a wall.");


                    } else if(Gametiles[y][x-1] instanceof Traps) {

                        if(Gametiles[y][x-1].toString().equals("MST")){
                            HP-=1;
                            score-=5;
                            Gametiles[y][x-1]=this;
                            Gametiles[y][x]=null;
                            x-=1;
                            setLastTurnAction(this + " moved into a mouse trap from [" + y + "][" + (x + 1) + "] to [" + y + "][" + x + "] , lost 1 HP and 5 scores.");

                        }
                        else if(Gametiles[y][x-1].toString().equals("BMB")){
                            HP-=2;
                            score-=10;
                            Gametiles[y][x-1]=this;
                            Gametiles[y][x]=null;
                            x-=1;
                            setLastTurnAction(this + " moved into a bomb from [" + y + "][" + (x + 1) + "] to [" + y + "][" + x + "] , lost 2 HP and 10 scores.");


                        }
                        else if (Gametiles[y][x-1].toString().equals("TNT")) {
                            HP-=3;
                            score-=15;
                            Gametiles[y][x-1]=this;
                            Gametiles[y][x]=null;
                            x-=1;
                            setLastTurnAction(this + " moved into a TNT from [" + y + "][" + (x + 1) + "] to [" + y + "][" + x + "], lost 3 HP and 15 scores.");

                        }

                    }
                    else if(Gametiles[y][x-1] instanceof Spin){
                        ((Spin) Gametiles[y][x - 1]).reSpawn(Gametiles);
                        Gametiles[y][x - 1] = this;
                        Gametiles[y][x] = null;
                        x-=1;
                        DoSpin(Gametiles , EnemyPlayer);

                    }

                    else if(Gametiles[y][x-1] instanceof Portal){
                        Gametiles[y][x]=null;
                        x-=1;
                        Teleport(Gametiles);
                        if(!teleported){
                            x+=1;
                            Gametiles[y][x]=this;
                        }
                    }
                    else if (Gametiles[y][x-1] instanceof HPBlocks) {
                        Gametiles[y][x]=null;
                        Gametiles[y][x - 1] = this;
                        x-=1;
                        randomHP();

                    }

                    else {
                        System.out.println("you cannot move into that space");
                        // handle possibilities
                    }
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("cannot move outside Gametiles");
                    break;
                }
                break;
            case "D": // right
                try {
                    if (Gametiles[y][x + 1] == null) {
                        Gametiles[y][x + 1] = this;
                        Gametiles[y][x] = null;
                        x += 1;
                        setLastTurnAction(this + " moved from [" + y + "][" + (x - 1) + "] to [" + y + "][" + x + "].");
                    } else if (Gametiles[y][x + 1] instanceof Treasure) {
                        score += 10;
                        ((Treasure) Gametiles[y][x + 1]).reSpawn(Gametiles);
                        Gametiles[y][x + 1] = this;
                        Gametiles[y][x] = null;
                        x += 1;
                        setLastTurnAction(this + " moved from [" + y + "][" + (x - 1) + "] to [" + y + "][" + x + "] picked up treasure and obtained +10 Scores. ");
                    }else if (Gametiles[y][x + 1] instanceof walls) {
                        System.out.println("you cannot move into a wall");
                        setLastTurnAction(this + " tried to walk into a wall.");


                    }
                    else if(Gametiles[y][x + 1] instanceof Traps) {

                        if(Gametiles[y][x + 1].toString().equals("MST")){
                            HP-=1;
                            score-=5;
                            Gametiles[y][x + 1]=this;
                            Gametiles[y][x]=null;
                            x += 1;
                            setLastTurnAction(this + " moved into a mouse trap from [" + y + "][" + (x - 1) + "] to [" + y + "][" + x + "] , lost 1 HP and 5 scores.");

                        }
                        else if(Gametiles[y][x + 1].toString().equals("BMB")){
                            HP-=2;
                            score-=10;
                            Gametiles[y][x + 1]=this;
                            Gametiles[y][x]=null;
                            x += 1;
                            setLastTurnAction(this + " moved into a bomb from [" + y + "][" + (x - 1) + "] to [" + y + "][" + x + "] , lost 2 HP and 10 scores.");


                        }
                        else if (Gametiles[y][x + 1].toString().equals("TNT")) {
                            HP-=3;
                            score-=15;
                            Gametiles[y][x + 1]=this;
                            Gametiles[y][x]=null;
                            x += 1;
                            setLastTurnAction(this + " moved into a TNT from [" + y + "][" + (x - 1) + "] to [" + y + "][" + x + "], lost 3 HP and 15 scores.");

                        }

                    }
                    else if(Gametiles[y][x+1] instanceof Spin){
                        ((Spin) Gametiles[y][x + 1]).reSpawn(Gametiles);
                        Gametiles[y][x + 1] = this;
                        Gametiles[y][x] = null;
                        x+=1;
                        DoSpin(Gametiles , EnemyPlayer);
                    }
                    else if(Gametiles[y][x+1] instanceof Portal){
                        Gametiles[y][x]=null;
                        x+=1;
                        Teleport(Gametiles);
                        if(!teleported){
                            x-=1;
                            Gametiles[y][x]=this;

                        }
                    }
                    else if (Gametiles[y][x+1] instanceof HPBlocks) {
                        Gametiles[y][x]=null;
                        Gametiles[y][x + 1] = this;
                        x+=1;
                        randomHP();

                    }




                    else {
                        System.out.println("you cannot move into that space");

                        // handle possibilities
                    }
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("cannot move outside gametiles");
                    break;
                }
                break;
            case "W": // up
                try {
                    if (Gametiles[y - 1][x] == null) {
                        Gametiles[y - 1][x] = this;
                        Gametiles[y][x] = null;
                        y -= 1;
                        setLastTurnAction(this + " moved from [" + (y + 1) + "][" + x + "] to [" + y + "][" + x + "].");
                    } else if (Gametiles[y - 1][x] instanceof Treasure) {
                        score += 10;
                        ((Treasure) Gametiles[y - 1][x]).reSpawn(Gametiles);
                        Gametiles[y - 1][x] = this;
                        Gametiles[y][x] = null;
                        y -= 1;
                        setLastTurnAction(this + " moved from [" + (y + 1) + "][" + x + "] to [" + y + "][" + x + "] picked up treasure and obtained +10 Scores. ");
                    } else if (Gametiles[y - 1][x] instanceof walls) {
                        System.out.println("you cannot move into a wall");
                        setLastTurnAction(this + " tried to walk into a wall.");


                    }
                    else if(Gametiles[y - 1][x] instanceof Traps) {

                        if(Gametiles[y - 1][x].toString().equals("MST")){
                            HP-=1;
                            score-=5;
                            Gametiles[y - 1][x]=this;
                            Gametiles[y][x]=null;
                            y -= 1;
                            setLastTurnAction(this + " moved into a mouse trap from [" + (y + 1) + "][" + x + "] to [" + y + "][" + x + "] , lost 1 HP and 5 scores.");

                        }
                        else if(Gametiles[y - 1][x].toString().equals("BMB")){
                            HP-=2;
                            score-=10;
                            Gametiles[y - 1][x]=this;
                            Gametiles[y][x]=null;
                            y -= 1;
                            setLastTurnAction(this + " moved into a bomb from [" + (y + 1) + "][" + x + "] to [" + y + "][" + x + "] , lost 2 HP and 10 scores.");


                        }
                        else if (Gametiles[y - 1][x].toString().equals("TNT")) {
                            HP-=3;
                            score-=15;
                            Gametiles[y - 1][x]=this;
                            Gametiles[y][x]=null;
                            y -= 1;
                            setLastTurnAction(this + " moved into a TNT from [" + (y + 1) + "][" + x + "] to [" + y + "][" + x + "], lost 3 HP and 15 scores.");

                        }

                    }
                    else if(Gametiles[y-1][x] instanceof Spin){
                        ((Spin) Gametiles[y-1][x]).reSpawn(Gametiles);
                        Gametiles[y-1][x] = this;
                        Gametiles[y][x] = null;
                        y-=1;
                        DoSpin(Gametiles , EnemyPlayer);
                    }
                    else if(Gametiles[y-1][x] instanceof Portal){
                        Gametiles[y][x]=null;
                        y-=1;
                        Teleport(Gametiles);
                        if(!teleported){
                            y+=1;
                            Gametiles[y][x]=this;

                        }
                    }
                    else if (Gametiles[y-1][x] instanceof HPBlocks) {
                        Gametiles[y][x]=null;
                        Gametiles[y-1][x] = this;
                        y-=1;
                        randomHP();

                    }




                    else {
                        System.out.println("you cannot move into that space");

                        // handle possibilities
                    }
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("cannot move outside gametiles");
                    break;
                }
                break;
            case "S": // down
                try {
                    if (Gametiles[y + 1][x] == null) {
                        Gametiles[y + 1][x] = this;
                        Gametiles[y][x] = null;
                        y += 1;
                        setLastTurnAction(this + " moved from [" + (y - 1) + "][" + x + "] to [" + y + "][" + x + "].");
                    } else if (Gametiles[y +1][x] instanceof Treasure) {
                        score += 10;
                        ((Treasure) Gametiles[y +1][x]).reSpawn(Gametiles);
                        Gametiles[y +1][x] = this;
                        Gametiles[y][x] = null;
                        y += 1;
                        setLastTurnAction(this + " moved from [" + (y -1) + "][" + x + "] to [" + y + "][" + x + "] picked up treasure and obtained +10 Scores. ");
                    } else if (Gametiles[y+1][x] instanceof walls) {
                        System.out.println("you cannot move into a wall");
                        setLastTurnAction(this + " tried to walk into a wall.");


                    }
                    else if(Gametiles[y+1][x] instanceof Traps) {

                        if(Gametiles[y+1][x].toString().equals("MST")){
                            HP-=1;
                            score-=5;
                            Gametiles[y+1][x]=this;
                            Gametiles[y][x]=null;
                            y += 1;
                            setLastTurnAction(this + " moved into a mouse trap from [" + (y -1) + "][" + x + "] to [" + y + "][" + x + "] , lost 1 HP and 5 scores.");

                        }
                        else if(Gametiles[y+1][x].toString().equals("BMB")){
                            HP-=2;
                            score-=10;
                            Gametiles[y+1][x]=this;
                            Gametiles[y][x]=null;
                            y += 1;
                            setLastTurnAction(this + " moved into a bomb from [" + (y -1) + "][" + x + "] to [" + y + "][" + x + "] , lost 2 HP and 10 scores.");


                        }
                        else if (Gametiles[y+1][x].toString().equals("TNT")) {
                            HP-=3;
                            score-=15;
                            Gametiles[y+1][x]=this;
                            Gametiles[y][x]=null;
                            y += 1;
                            setLastTurnAction(this + " moved into a TNT from [" + (y -1) + "][" + x + "] to [" + y + "][" + x + "], lost 3 HP and 15 scores.");

                        }

                    }
                    else if(Gametiles[y+1][x] instanceof Spin){
                        ((Spin) Gametiles[y+1][x]).reSpawn(Gametiles);
                        Gametiles[y+1][x] = this;
                        Gametiles[y][x] = null;
                        y+=1;
                        DoSpin(Gametiles , EnemyPlayer);
                    }

                    else if(Gametiles[y+1][x] instanceof Portal){
                        Gametiles[y][x]=null;
                        y+=1;
                        Teleport(Gametiles);
                        if(!teleported){
                            y-=1;
                            Gametiles[y][x]=this;

                        }
                    }
                    else if (Gametiles[y+1][x] instanceof HPBlocks) {
                        Gametiles[y][x]=null;
                        Gametiles[y+1][x] = this;
                        y+=1;
                        randomHP();

                    }



                    else {
                        System.out.println("you cannot move into that space");

                        // handle possibilities
                    }
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("cannot move outside gametiles");
                    break;
                }
                break;
        }
    }

    //------------------HUGE METHODS------------------------
    public void Destruction(Object[][] Gametiles , String Directionkey) {
        if(this.DestructionCount>0){
            switch (Directionkey) {
                case "A": //left
                    try {
                        if (Gametiles[y][x - 1] == null) {
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " used destruction on [" + y + "] [" + (x - 1) + "] which was empty.");
                        } else if (((Entity) Gametiles[y][x - 1]).isDestroyable()) {
                            this.DestructionCount -= 1;
                            Gametiles[y][x - 1] = null;
                            setLastTurnAction(this + " used destruction ability on a destroyable entity on [" + y + "] [" + (x - 1) + "]. ");
                        } else if (!((Entity) Gametiles[y][x - 1]).isDestroyable()) {
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " wasted a destruction ability on undestroyable entity on [" + y + "] [" + (x - 1) + "]. ");

                        } else if(IsOutOfBoard(x-1 , y)){
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " used destroying ability outside the border , wasted ");

                        }

                    } catch (IndexOutOfBoundsException e) {
                        System.out.println(" you cannot use destruction outside the gameboard.");
                        this.DestructionCount -= 1;
                        setLastTurnAction(this + " used destroying ability outside the border , wasted ");


                        break;

                    }
                    break;
                case "D": //right
                    try {
                        if (Gametiles[y][x + 1] == null) {
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " used destruction on [" + y + "] [" + (x + 1) + "] which was empty.");
                        } else if (((Entity) Gametiles[y][x + 1]).isDestroyable()) {
                            this.DestructionCount -= 1;
                            Gametiles[y][x + 1] = null;
                            setLastTurnAction(this + " used destruction ability on a destroyable entity on [" + y + "] [" + (x + 1) + "]. ");
                        } else if (!((Entity) Gametiles[y][x + 1]).isDestroyable()) {
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " wasted a destruction ability on undestroyable entity on [" + y + "] [" + (x + 1) + "]. ");

                        }else if(IsOutOfBoard(x+1 , y)){
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " used destroying ability outside the border , wasted ");

                        }


                    } catch (IndexOutOfBoundsException e) {
                        System.out.println(" you cannot use destruction outside the gameboard.");
                        this.DestructionCount -= 1;
                        setLastTurnAction(this + " used destroying ability outside the border , wasted ");


                        break;

                    }
                    break;
                case "W": //up
                    try {
                        if (Gametiles[y - 1][x] == null) {
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " used destruction on [" + (y - 1) + "] [" + (x) + "] which was empty.");
                        } else if (((Entity) Gametiles[y - 1][x]).isDestroyable()) {
                            this.DestructionCount -= 1;
                            Gametiles[y - 1][x] = null;
                            setLastTurnAction(this + " used destruction ability on a destroyable entity on [" + (y - 1) + "] [" + (x) + "]. ");
                        } else if (!((Entity) Gametiles[y - 1][x]).isDestroyable()) {
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " wasted a destruction ability on undestroyable entity on [" + (y - 1) + "] [" + (x) + "]. ");

                        }
                        else if(IsOutOfBoard(x , y-1)){
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " used destroying ability outside the border , wasted ");

                        }


                    } catch (IndexOutOfBoundsException e) {
                        System.out.println(" you cannot use destruction outside the gameboard.");
                        this.DestructionCount -= 1;
                        setLastTurnAction(this + " used destroying ability outside the border , wasted ");


                        break;

                    }
                    break;
                case "S": //up
                    try {
                        if (Gametiles[y + 1][x] == null) {
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " used destruction on [" + (y + 1) + "] [" + (x) + "] which was empty.");
                        } else if (((Entity) Gametiles[y + 1][x]).isDestroyable()) {
                            this.DestructionCount -= 1;
                            Gametiles[y + 1][x] = null;
                            setLastTurnAction(this + " used destruction ability on a destroyable entity on [" + (y + 1) + "] [" + (x) + "]. ");
                        } else if (!((Entity) Gametiles[y + 1][x]).isDestroyable()) {
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " wasted a destruction ability on undestroyable entity on [" + (y + 1) + "] [" + (x) + "]. ");

                        }else if(IsOutOfBoard(x , y+1)){
                            this.DestructionCount -= 1;
                            setLastTurnAction(this + " used destroying ability outside the border , wasted ");

                        }


                    } catch (IndexOutOfBoundsException e) {
                        System.out.println(" you cannot use destruction outside the gameboard.");
                        this.DestructionCount -= 1;
                        setLastTurnAction(this + " used destroying ability outside the border , wasted ");

                        break;

                    }
                    break;


            }
        }
        else {
            setLastTurnAction(this + " doesn't have any destruction ability left , wasted their turn");
        }
    }
    public void SpawnTrap(Object[][] Gametiles , String Directionkey){
        if(SpawnTrapCount>0){
            switch (Directionkey){
                case "A":
                    try {
                        if(Gametiles[y][x-1]==null){
                            this.SpawnTrapCount-=1;
                            CreateRandomTrap(Gametiles , x-1 , y);
                            setLastTurnAction(this + " spawned a trap on [" + y + "] [" + (x-1) +"]");
                        }
                        else if(Gametiles[y][x-1] instanceof Player){
                            this.SpawnTrapCount-=1;
                            String enemy = ((Player)Gametiles[y][x-1]).toString();
                            ((Player)Gametiles[y][x-1]).RandomDamage();
                            ((Player)Gametiles[y][x-1]).GoHome(Gametiles);
                            Gametiles[y][x-1]=null;
                            setLastTurnAction(this + " used spawn trap on" + enemy + " and sent them back home.");

                        }else {
                            this.SpawnTrapCount-=1;

                            setLastTurnAction(this + " tried spawning their trap on an invalid place , wasted their turn.");

                        }

                    }catch (IndexOutOfBoundsException e){
                        System.out.println(" you cannot use destruction outside the gameboard.");
                        this.DestructionCount -= 1;
                        setLastTurnAction(this + " used Spawn Trap ability outside the border , wasted ");

                        break;

                    }
                    break;
                case "D":
                    try {
                        if(Gametiles[y][x+1]==null){
                            this.SpawnTrapCount-=1;
                            CreateRandomTrap(Gametiles , x+1 , y);
                            setLastTurnAction(this + " spawned a trap on [" + y + "] [" + (x+1) +"]");
                        }
                        else if(Gametiles[y][x+1] instanceof Player){
                            this.SpawnTrapCount-=1;
                            String enemy = ((Player)Gametiles[y][x+1]).toString();
                            ((Player)Gametiles[y][x+1]).RandomDamage();
                            ((Player)Gametiles[y][x+1]).GoHome(Gametiles);
                            Gametiles[y][x+1]=null;
                            setLastTurnAction(this + " used spawn trap on" + enemy + " and sent them back home.");

                        }else {
                            this.SpawnTrapCount-=1;

                            setLastTurnAction(this + " tried spawning their trap on an invalid place , wasted their turn.");

                        }

                    }catch (IndexOutOfBoundsException e){
                        System.out.println(" you cannot use destruction outside the gameboard.");
                        this.DestructionCount -= 1;
                        setLastTurnAction(this + " used Spawn Trap ability outside the border , wasted ");

                        break;

                    }

                    break;
                case "W":
                    try {
                        if(Gametiles[y-1][x]==null){
                            this.SpawnTrapCount-=1;
                            CreateRandomTrap(Gametiles , x , y-1);
                            setLastTurnAction(this + " spawned a trap on [" + (y-1) + "] [" + x +"]");
                        }
                        else if(Gametiles[y-1][x] instanceof Player){
                            this.SpawnTrapCount-=1;
                            String enemy = ((Player)Gametiles[y-1][x]).toString();
                            ((Player)Gametiles[y-1][x]).RandomDamage();
                            ((Player)Gametiles[y-1][x]).GoHome(Gametiles);
                            Gametiles[y-1][x]=null;
                            setLastTurnAction(this + " used spawn trap on" + enemy + " and sent them back home.");

                        }else {
                            this.SpawnTrapCount-=1;

                            setLastTurnAction(this + " tried spawning their trap on an invalid place , wasted their turn.");

                        }

                    }catch (IndexOutOfBoundsException e){
                        System.out.println(" you cannot use destruction outside the gameboard.");
                        this.DestructionCount -= 1;
                        setLastTurnAction(this + " used Spawn Trap ability outside the border , wasted ");

                        break;

                    }
                    break;
                case "S":
                    try {
                        if(Gametiles[y+1][x]==null){
                            this.SpawnTrapCount-=1;
                            CreateRandomTrap(Gametiles , x , y+1);
                            setLastTurnAction(this + " spawned a trap on [" + (y+1) + "] [" + x +"]");
                        }
                        else if(Gametiles[y+1][x] instanceof Player){
                            this.SpawnTrapCount-=1;
                            String enemy = ((Player)Gametiles[y+1][x]).toString();
                            ((Player)Gametiles[y+1][x]).RandomDamage();
                            ((Player)Gametiles[y+1][x]).GoHome(Gametiles);
                            Gametiles[y+1][x]=null;
                            setLastTurnAction(this + " used spawn trap on" + enemy + " and sent them back home.");

                        }else {
                            this.SpawnTrapCount-=1;

                            setLastTurnAction(this + " tried spawning their trap on an invalid place , wasted their turn.");

                        }

                    }catch (IndexOutOfBoundsException e){
                        System.out.println(" you cannot use destruction outside the gameboard.");
                        this.DestructionCount -= 1;
                        setLastTurnAction(this + " used Spawn Trap ability outside the border , wasted ");

                        break;

                    }

                    break;



            }

        }
        else {
            setLastTurnAction(this + " doesn't have any Spawn Traps ability left , wasted their turn");


        }

    }
    public void LongJump(Object[][] Gametiles , String DirectionKey , Player EnemyPlayer){
        if(this.LongJumpCount>0){
            this.LongJumpCount-=1;
            switch (DirectionKey) {
                case "A": // left
                    try {
                        if (Gametiles[y][x - 2] == null) {
                            Gametiles[y][x - 2] = this;
                            Gametiles[y][x] = null;
                            x -= 2;
                            setLastTurnAction(this + " long jumped from [" + y + "][" + (x + 2) + "] to [" + y + "][" + x + "].");
                        } else if (Gametiles[y][x - 2] instanceof Treasure) {
                            score += 10;
                            ((Treasure) Gametiles[y][x - 2]).reSpawn(Gametiles);
                            Gametiles[y][x - 2] = this;
                            Gametiles[y][x] = null;
                            x -= 2;
                            setLastTurnAction(this + " long jumped from [" + y + "][" + (x + 2) + "] to [" + y + "][" + x + "] picked up treasure and obtained +10 Scores. ");
                        } else if (Gametiles[y][x - 2] instanceof walls) {
                            System.out.println("you cannot long jump into a wall");
                            setLastTurnAction(this + " tried to long jump into a wall.");


                        } else if(Gametiles[y][x-2] instanceof Traps) {

                            if(Gametiles[y][x-2].toString().equals("MST")){
                                HP-=1;
                                score-=5;
                                Gametiles[y][x-2]=this;
                                Gametiles[y][x]=null;
                                x-=2;
                                setLastTurnAction(this + " long jumped into a mouse trap from [" + y + "][" + (x + 2) + "] to [" + y + "][" + x + "] , lost 1 HP and 5 scores.");

                            }
                            else if(Gametiles[y][x-2].toString().equals("BMB")){
                                HP-=2;
                                score-=10;
                                Gametiles[y][x-2]=this;
                                Gametiles[y][x]=null;
                                x-=2;
                                setLastTurnAction(this + " long jumped into a bomb from [" + y + "][" + (x + 2) + "] to [" + y + "][" + x + "] , lost 2 HP and 10 scores.");


                            }
                            else if (Gametiles[y][x-2].toString().equals("TNT")) {
                                HP-=3;
                                score-=15;
                                Gametiles[y][x-2]=this;
                                Gametiles[y][x]=null;
                                x-=2;
                                setLastTurnAction(this + " long jumped into a TNT from [" + y + "][" + (x + 2) + "] to [" + y + "][" + x + "], lost 3 HP and 15 scores.");

                            }

                        }
                        else if(Gametiles[y][x-2] instanceof Spin){
                            ((Spin) Gametiles[y][x - 2]).reSpawn(Gametiles);
                            Gametiles[y][x - 2] = this;
                            Gametiles[y][x] = null;
                            x-=2;
                            DoSpin(Gametiles , EnemyPlayer);
                        }

                        else if(Gametiles[y][x-2] instanceof Portal){
                            Gametiles[y][x]=null;
                            x-=2;
                            Teleport(Gametiles);
                            if(!teleported){
                                x+=2;
                                Gametiles[y][x]=this;

                            }
                        }
                        else if (Gametiles[y][x-2] instanceof HPBlocks) {
                            Gametiles[y][x]=null;
                            Gametiles[y][x-2] = this;
                            x-=2;
                            randomHP();

                        }



                        else {
                            System.out.println("you cannot long jump into that space");
                            // handle possibilities
                        }
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("cannot long jump outside Gametiles");
                        break;
                    }
                    break;
                case "D": // right
                    try {
                        if (Gametiles[y][x + 2] == null) {
                            Gametiles[y][x + 2] = this;
                            Gametiles[y][x] = null;
                            x += 2;
                            setLastTurnAction(this + " long jumped from [" + y + "][" + (x - 2) + "] to [" + y + "][" + x + "].");
                        } else if (Gametiles[y][x + 2] instanceof Treasure) {
                            score += 10;
                            ((Treasure) Gametiles[y][x + 2]).reSpawn(Gametiles);
                            Gametiles[y][x + 2] = this;
                            Gametiles[y][x] = null;
                            x += 2;
                            setLastTurnAction(this + " long jumped from [" + y + "][" + (x - 2) + "] to [" + y + "][" + x + "] picked up treasure and obtained +10 Scores. ");
                        }else if (Gametiles[y][x + 2] instanceof walls) {
                            System.out.println("you cannot long jump into a wall");
                            setLastTurnAction(this + " tried to long jump into a wall.");


                        }
                        else if(Gametiles[y][x + 2] instanceof Traps) {

                            if(Gametiles[y][x + 2].toString().equals("MST")){
                                HP-=1;
                                score-=5;
                                Gametiles[y][x + 2]=this;
                                Gametiles[y][x]=null;
                                x += 2;
                                setLastTurnAction(this + " long jumped into a mouse trap from [" + y + "][" + (x - 2) + "] to [" + y + "][" + x + "] , lost 1 HP and 5 scores.");

                            }
                            else if(Gametiles[y][x + 2].toString().equals("BMB")){
                                HP-=2;
                                score-=10;
                                Gametiles[y][x + 2]=this;
                                Gametiles[y][x]=null;
                                x += 2;
                                setLastTurnAction(this + " long jumped into a bomb from [" + y + "][" + (x - 2) + "] to [" + y + "][" + x + "] , lost 2 HP and 10 scores.");


                            }
                            else if (Gametiles[y][x + 2].toString().equals("TNT")) {
                                HP-=3;
                                score-=15;
                                Gametiles[y][x + 2]=this;
                                Gametiles[y][x]=null;
                                x += 2;
                                setLastTurnAction(this + " long jumped into a TNT from [" + y + "][" + (x - 2) + "] to [" + y + "][" + x + "], lost 3 HP and 15 scores.");

                            }

                        }
                        else if(Gametiles[y][x+2] instanceof Spin){
                            ((Spin) Gametiles[y][x + 2]).reSpawn(Gametiles);
                            Gametiles[y][x + 2] = this;
                            Gametiles[y][x] = null;
                            x += 2;
                            DoSpin(Gametiles , EnemyPlayer);
                        }
                        else if(Gametiles[y][x+2] instanceof Portal){
                            Gametiles[y][x]=null;
                            x+=2;
                            Teleport(Gametiles);
                            if(!teleported){
                                x-=2;
                                Gametiles[y][x]=this;

                            }
                        }
                        else if (Gametiles[y][x+2] instanceof HPBlocks) {
                            Gametiles[y][x]=null;
                            Gametiles[y][x+2] = this;
                            x+=2;
                            randomHP();

                        }




                        else {
                            System.out.println("you cannot long jump into that space");

                            // handle possibilities
                        }
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("cannot long jump outside gametiles");
                        break;
                    }
                    break;
                case "W": // up
                    try {
                        if (Gametiles[y - 2][x] == null) {
                            Gametiles[y - 2][x] = this;
                            Gametiles[y][x] = null;
                            y -= 2;
                            setLastTurnAction(this + " long jumped from [" + (y + 2) + "][" + x + "] to [" + y + "][" + x + "].");
                        } else if (Gametiles[y - 2][x] instanceof Treasure) {
                            score += 10;
                            ((Treasure) Gametiles[y - 2][x]).reSpawn(Gametiles);
                            Gametiles[y - 2][x] = this;
                            Gametiles[y][x] = null;
                            y -= 2;
                            setLastTurnAction(this + " long jumped from [" + (y + 2) + "][" + x + "] to [" + y + "][" + x + "] picked up treasure and obtained +10 Scores. ");
                        } else if (Gametiles[y - 2][x] instanceof walls) {
                            System.out.println("you cannot long jump into a wall");
                            setLastTurnAction(this + " tried to long jump into a wall.");


                        }
                        else if(Gametiles[y - 2][x] instanceof Traps) {

                            if(Gametiles[y - 2][x].toString().equals("MST")){
                                HP-=1;
                                score-=5;
                                Gametiles[y - 2][x]=this;
                                Gametiles[y][x]=null;
                                y -= 2;
                                setLastTurnAction(this + " long jumped into a mouse trap from [" + (y + 2) + "][" + x + "] to [" + y + "][" + x + "] , lost 1 HP and 5 scores.");

                            }
                            else if(Gametiles[y - 2][x].toString().equals("BMB")){
                                HP-=2;
                                score-=10;
                                Gametiles[y - 2][x]=this;
                                Gametiles[y][x]=null;
                                y -= 2;
                                setLastTurnAction(this + " long jumped into a bomb from [" + (y + 2) + "][" + x + "] to [" + y + "][" + x + "] , lost 2 HP and 10 scores.");


                            }
                            else if (Gametiles[y - 2][x].toString().equals("TNT")) {
                                HP-=3;
                                score-=15;
                                Gametiles[y - 2][x]=this;
                                Gametiles[y][x]=null;
                                y -= 2;
                                setLastTurnAction(this + " long jumped into a TNT from [" + (y + 2) + "][" + x + "] to [" + y + "][" + x + "], lost 3 HP and 15 scores.");

                            }


                        }
                        else if(Gametiles[y-2][x] instanceof Spin){
                            ((Spin) Gametiles[y-2][x]).reSpawn(Gametiles);
                            Gametiles[y-2][x] = this;
                            Gametiles[y][x] = null;
                            y -= 2;
                            DoSpin(Gametiles , EnemyPlayer);
                        }
                        else if(Gametiles[y-2][x] instanceof Portal){
                            Gametiles[y][x]=null;
                            y-=2;
                            Teleport(Gametiles);
                            if(!teleported){
                                y+=2;
                                Gametiles[y][x]=this;

                            }
                        }
                        else if (Gametiles[y-2][x] instanceof HPBlocks) {
                            Gametiles[y][x]=null;
                            Gametiles[y-2][x] = this;
                            y-=2;
                            randomHP();

                        }



                        else {
                            System.out.println("you cannot long jump into that space");

                            // handle possibilities
                        }
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("cannot long jump outside gametiles");
                        break;
                    }
                    break;
                case "S": // down
                    try {
                        if (Gametiles[y + 2][x] == null) {
                            Gametiles[y + 2][x] = this;
                            Gametiles[y][x] = null;
                            y += 2;
                            setLastTurnAction(this + " long jumped from [" + (y - 2) + "][" + x + "] to [" + y + "][" + x + "].");
                        } else if (Gametiles[y +2][x] instanceof Treasure) {
                            score += 10;
                            ((Treasure) Gametiles[y +2][x]).reSpawn(Gametiles);
                            Gametiles[y +2][x] = this;
                            Gametiles[y][x] = null;
                            y += 2;
                            setLastTurnAction(this + " long jumped from [" + (y - 2) + "][" + x + "] to [" + y + "][" + x + "] picked up treasure and obtained +10 Scores. ");
                        } else if (Gametiles[y+2][x] instanceof walls) {
                            System.out.println("you cannot long jump into a wall");
                            setLastTurnAction(this + " tried to long jump into a wall.");


                        }
                        else if(Gametiles[y+2][x] instanceof Traps) {

                            if(Gametiles[y+2][x].toString().equals("MST")){
                                HP-=1;
                                score-=5;
                                Gametiles[y+2][x]=this;
                                Gametiles[y][x]=null;
                                y += 2;
                                setLastTurnAction(this + " long jumped into a mouse trap from [" + (y -2) + "][" + x + "] to [" + y + "][" + x + "] , lost 1 HP and 5 scores.");

                            }
                            else if(Gametiles[y+2][x].toString().equals("BMB")){
                                HP-=2;
                                score-=10;
                                Gametiles[y+2][x]=this;
                                Gametiles[y][x]=null;
                                y += 2;
                                setLastTurnAction(this + " long jumped into a bomb from [" + (y - 2 ) + "][" + x + "] to [" + y + "][" + x + "] , lost 2 HP and 10 scores.");


                            }
                            else if (Gametiles[y+2][x].toString().equals("TNT")) {
                                HP-=3;
                                score-=15;
                                Gametiles[y+2][x]=this;
                                Gametiles[y][x]=null;
                                y += 2;
                                setLastTurnAction(this + " long jumped into a TNT from [" + (y -2) + "][" + x + "] to [" + y + "][" + x + "], lost 3 HP and 15 scores.");

                            }

                        }
                        else if(Gametiles[y+2][x] instanceof Spin){
                            ((Spin) Gametiles[y+2][x]).reSpawn(Gametiles);
                            Gametiles[y+2][x] = this;
                            Gametiles[y][x] = null;
                            y += 2;
                            DoSpin(Gametiles , EnemyPlayer);
                        }
                        else if(Gametiles[y+2][x] instanceof Portal){
                            Gametiles[y][x]=null;
                            y+=2;
                            Teleport(Gametiles);
                            if(!teleported){
                                y-=2;
                                Gametiles[y][x]=this;

                            }
                        }
                        else if (Gametiles[y=2][x] instanceof HPBlocks) {
                            Gametiles[y][x]=null;
                            Gametiles[y=2][x] = this;
                            y+=2;
                            randomHP();

                        }



                        else {
                            System.out.println("you cannot long jump into that space");

                            // handle possibilities
                        }
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("cannot long jump outside gametiles");
                        break;
                    }
                    break;
            }


        }else {
            System.out.println(this + " doesn't have enough long jumps left , wasted their turn.");
        }
    }
    public void play(Object[][] GameTiles , String Choice , Player EnemyPlayer) {

        while (true) {
            if (Choice.length() > 2)
                continue;

            switch (Choice) {
                case "A":
                case "a":
                    Move(GameTiles, "A" , EnemyPlayer);
                    break;
                case "D":
                case "d":
                    Move(GameTiles, "D" , EnemyPlayer);
                    break;
                case "W":
                case "w":
                    Move(GameTiles, "W" , EnemyPlayer);
                    break;
                case "S":
                case "s":
                    Move(GameTiles, "S" , EnemyPlayer);
                    break;
                case "AD" :
                case "ad":
                    Destruction(GameTiles , "A");
                    break;
                case "DD" :
                case "dd":
                    Destruction(GameTiles , "D");
                    break;
                case "WD" :
                case "wd":
                    Destruction(GameTiles , "W");
                    break;
                case "SD" :
                case "sd":
                    Destruction(GameTiles , "S");
                    break;
                case "AT":
                case "at":
                    SpawnTrap( GameTiles , "A");
                    break;
                case "DT":
                case "dt":
                    SpawnTrap( GameTiles , "D");
                    break;
                case "WT":
                case "wt":
                    SpawnTrap( GameTiles , "W");
                    break;
                case "ST":
                case "st":
                    SpawnTrap( GameTiles , "S");
                    break;
                case "AJ":
                case "aj":
                    LongJump( GameTiles , "A" , EnemyPlayer);
                    break;
                case "DJ":
                case "dj":
                    LongJump( GameTiles , "D" , EnemyPlayer);
                    break;
                case "WJ":
                case "wj":
                    LongJump( GameTiles , "W" , EnemyPlayer);
                    break;
                case "SJ":
                case "sj":
                    LongJump( GameTiles , "S" , EnemyPlayer);
                    break;

                default:
                    Choice = input.nextLine();
                    continue;
            }
            break;
        }

    }
    public void DoSpin(Object[][] Gametiles , Player EnemyPlayer){

        int RandomChoice = random.nextInt(1 , 8);
        switch (RandomChoice){
            case 1:
                this.setLastTurnAction( this.toString() + "was sent back home from [ " + this.y + " ][ " + this.x + " ]\ndue to walking on a spin.");
                Gametiles[this.y][this.x]=null;
                this.GoHome(Gametiles);
                break;
            case 2:
                this.setLastTurnAction( EnemyPlayer.toString() + "was sent back home from [ " + EnemyPlayer.y + " ][ " + EnemyPlayer.x + " ]\ndue to " + this.toString() + "walking on a spin.");
                Gametiles[EnemyPlayer.y][EnemyPlayer.x]=null;
                EnemyPlayer.GoHome(Gametiles);
                break;
            case 3:
                this.setLastTurnAction("3 TNT's were added to gameboard due to "+ this.toString() + " walking on a SPIN");
                int addturns=0;
                CheckEmpty : while (true) {
                    int randomx = random.nextInt(0, 10);
                    int randomy = random.nextInt(0, 10);
                    if (Gametiles[randomx][randomy] == null) {
                        Gametiles[randomx][randomy] = new Traps(randomx, randomy, "TNT", false);
                        addturns ++;
                        if(addturns == 3){
                            break CheckEmpty;
                        }
                    }
                }
                break;

            case 4:
                this.setLastTurnAction("3 TNT's were removed from gameboard due to "+ this.toString() + " walking on a SPIN");
                int removeturns=0;
                CheckTrap : while (true) {
                    int randomx = random.nextInt(0, 10);
                    int randomy = random.nextInt(0, 10);
                    if (Gametiles[randomx][randomy] instanceof Traps) {
                        Gametiles[randomx][randomy] = null;
                        removeturns ++;
                        if(removeturns == 3){
                            break CheckTrap;
                        }
                    }
                }
                break;
            case 5:
                this.setLastTurnAction(this.toString() + " gained 1 destruction ability due to SPIN");
                this.DestructionCount+=1;
                break;
            case 6:
                this.setLastTurnAction(this.toString() + " gained 1 long jump ability due to SPIN");
                this.LongJumpCount+=1;
                break;
            case 7:
                this.setLastTurnAction(this.toString() + " gained 1 spawn trap ability due to SPIN");
                this.SpawnTrapCount+=1;
                break;
            default:




        }

    }
    public boolean IsOutOfBoard(int x , int y){
        if( (x>9||x<0) || (y>9 || y<0) ){
            return true;
        }
        return false;
    }

    public void Teleport(Object[][] Gametiles ){
        this.teleported = false;
        //find portal
        int portal1_column = 0;
        int portal2_column = 0;

        for(int i = 0 ; i<10 ; i++){
            if(Gametiles[0][i] instanceof Portal){
                portal1_column = i;
                break;
            }
        }
        for(int i = 0 ; i<10 ; i++){
            if(Gametiles[9][i] instanceof Portal){
                portal2_column = i;
                break;
            }
        }

        if( (this.x==portal2_column && this.y==9) ){

            if( (Gametiles[0][portal1_column-1]!=null) && (Gametiles[0][portal1_column+1]!=null) && (Gametiles[1][portal1_column]!=null) ){
                setLastTurnAction("you can't teleport tp the upper portal \nbecause there's no empty space on the other portal");
            }else {
                while (!teleported) {
                    int RandomChoice = random.nextInt(1, 4);
                    switch (RandomChoice) {
                        case 1:
                            if (Gametiles[0][portal1_column - 1] == null) {
                                Gametiles[0][portal1_column-1] = this;
                                this.x = portal1_column - 1;
                                this.y = 0;
                                setLastTurnAction(this + " teleported next to [" + (0) + "] [" + (portal1_column-1) + "] .");
                                this.teleported = true;
                            }
                            break;
                        case 2:
                            if (Gametiles[0][portal1_column + 1] == null) {
                                Gametiles[0][portal1_column+1] = this;
                                this.x = portal1_column + 1;
                                this.y = 0;
                                setLastTurnAction(this + " teleported next to [" + (0) + "] [" + (portal1_column+1) + "] .");
                                this.teleported = true;
                            }
                            break;
                        case 3:
                            if (Gametiles[1][portal1_column] == null) {
                                Gametiles[1][portal1_column] = this;
                                this.x = portal1_column;
                                this.y = 1;
                                setLastTurnAction(this + " teleported next to [" + (1) + "] [" + (portal1_column) + "] .");
                                this.teleported = true;
                            }
                            break;
                        default:
                            System.out.println("problem from generating random number in portal");
                    }
                }
            }

        } else if( (this.x==portal1_column && this.y==0) ){

            if( (Gametiles[9][portal2_column-1]!=null) && (Gametiles[9][portal2_column+1]!=null) && (Gametiles[8][portal2_column]!=null) ){
                setLastTurnAction("you can't teleport to the lower portal \nbecause there's no empty space on the other portal");
            }else {
                while (!teleported) {
                    int RandomChoice = random.nextInt(1, 4);
                    switch (RandomChoice) {
                        case 1:
                            if (Gametiles[9][portal2_column - 1] == null) {
                                Gametiles[9][portal2_column-1] = this;
                                this.x = portal2_column - 1;
                                this.y = 9;
                                setLastTurnAction(this + " teleported next to [" + (9) + "] [" + (portal2_column-1) + "] .");
                                this.teleported = true;
                            }
                            break;
                        case 2:
                            if (Gametiles[9][portal2_column + 1] == null) {
                                Gametiles[9][portal2_column+1] = this;
                                this.x = portal2_column + 1;
                                this.y = 9;
                                setLastTurnAction(this + " teleported next to [" + (9) + "] [" + (portal2_column+1) + "] .");
                                this.teleported = true;
                            }
                            break;
                        case 3:
                            if (Gametiles[8][portal2_column] == null) {
                                Gametiles[8][portal2_column] = this;
                                this.x = portal2_column;
                                this.y = 8;
                                setLastTurnAction(this + " teleported next to [" + (8) + "] [" + (portal2_column) + "] .");
                                this.teleported = true;
                            }
                            break;
                        default:
                            System.out.println("problem from generating random number in portal");
                    }
                }
            }

        }

    }
    public void CreateRandomTrap(Object[][] Gametiles , int x , int y){

        int RandomChoice = random.nextInt(1 , 4);

        switch (RandomChoice){
            case 1:
                Gametiles[y][x] = new Traps(x, y, "MST", true);
                break;
            case 2:
                Gametiles[y][x] = new Traps(x, y, "BMB", true);
                break;
            case 3:
                Gametiles[y][x] = new Traps(x, y, "TNT", false);
                break;
        }


    }
    public void GoHome(Object[][] Gametiles){
        Gametiles[this.home_y][this.home_x]=this;
        this.x=home_x;
        this.y=home_y;
    }
    public void RandomDamage(){
        int RandomAttackChoice = random.nextInt(1 ,4);
        switch (RandomAttackChoice){
            case 1:
                this.HP -= 1;
                this.score -= 5;
                break;
            case   2:
                this.HP -= 2;
                this.score -= 10;
                break;
            case 3:
                this.HP -= 3;
                this.score -= 15;
                break;
        }


    }

    @Override
    public String toString() {
        return Tag;
    }

    public int getHome_y() {
        return home_y;
    }

    public void setHome_y(int home_y) {
        this.home_y = home_y;
    }

    public void setHome_x(int home_x) {
        this.home_x = home_x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getHome_x() {
        return home_x;
    }
    public void randomHP(){
        int rhp = random.nextInt(0 , 3);
        switch (rhp){
            case 0:
                this.HP+=1;
                this.setLastTurnAction( this + " gained 1 HP due to stepping on an HP Block");
                break;
            case 1:
                this.HP+=2;
                this.setLastTurnAction( this + " gained 2 HP due to stepping on an HP Block");
                break;
            case 2:
                this.HP+=3;
                this.setLastTurnAction( this + " gained 3 HP due to stepping on an HP Block");
                break;
        }
    }
}
