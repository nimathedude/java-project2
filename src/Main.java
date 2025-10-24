import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import java.util.Random;
import java.util.Scanner;

public class Main implements Gameboard {
    transient Scanner input = new Scanner(System.in);

    transient Random random = new Random(new Date().getTime());
    Player Player1;
    Player Player2;

    public static final String GREEN_BACKGROUND = "\u001B[42m" ;
    public static final String WHITE_BACKGROUND = "\033[0;107m";
    public static final String BLUE_BRIGHT = "\033[0;94m";
    public static final String GREEN_BRIGHT = "\033[0;92m";
    public static final String YELLOW = "\033[0;93m";
    public static final String RESET = "\u001B[0m";
    public static final String BLACK = "\033[1;90m";

    public static final String RED = "\033[0;91m";
    public static final String RED_BRIGHT = "\033[0;91m";
    public static final String CYAN_BRIGHT = "\u001b[46;1m";
    public static final String BLACK_BRIGHT_BACKGROUND = "\u001b[40;1m";

    public static final String CYAN = "\u001B[36m";


    int Turn = 1;
    boolean DarkmodeIsOn = false;

    public static void main(String[] args) {

        new Main();

    }

    Main() {

        System.out.println("welcome to treasure hunt :)");
        System.out.println("1-new game \n2-load game \n3-exit game");
        input.nextInt();
        int firstchoice = input.nextInt();

        switch (firstchoice){
            case 1:

                boolean Gameover = false;

                // Spawn Players
                Player1 = new Player(9, 0, "PL1", false, 0, 5, 6, 3, 3, 9, 0);
                Player2 = new Player(0, 9, "PL2", false, 0, 5, 6, 3, 3, 0, 9);
                LogHolder Logs = new LogHolder();
                Gametiles[9][0] = Player2;
                Gametiles[0][9] = Player1;


                //------------portals------------

                while (true) {
                    int randomx1 = random.nextInt(1, 9);
                    int randomy1 = 0;
                    int randomx2 = random.nextInt(1, 9);
                    int randomy2 = 9;
                    if (Gametiles[randomy1][randomx1] == null && Gametiles[randomy2][randomx2] == null) {
                        Gametiles[randomy1][randomx1] = new Portal(randomy1, randomx1, randomy2, randomx2, "PRT", false);
                        Gametiles[randomy2][randomx2] = new Portal(randomy2, randomx2, randomy1, randomx1, "PRT", false);
                        break;
                    }

                }

                // Spawn treasure
                while (true) {
                    int randomx = random.nextInt(0, 10);
                    int randomy = random.nextInt(0, 10);
                    if (Gametiles[randomx][randomy] == null) {
                        Gametiles[randomx][randomy] = new Treasure(randomx, randomy, "TRS", false);
                        break;
                    }
                }

                //spawn walls
                for (int i = 0; i < 10; i++) {
                    while (true) {

                        int randomx = random.nextInt(0, 10);
                        int randomy = random.nextInt(0, 10);
                        if (Gametiles[randomx][randomy] == null) {
                            Gametiles[randomx][randomy] = new walls(randomx, randomy, "BWL", true);
                            break;
                        }
                    }
                }
                for (int i = 0; i < 10; i++) {

                    while (true) {
                        int randomx = random.nextInt(0, 10);
                        int randomy = random.nextInt(0, 10);
                        if (Gametiles[randomx][randomy] == null) {
                            Gametiles[randomx][randomy] = new walls(randomx, randomy, "UWL", false);
                            break;
                        }
                    }
                }


                // Spawn Traps
                for (int i = 0; i < 10; i++) {

                    while (true) {
                        int randomx = random.nextInt(0, 10);
                        int randomy = random.nextInt(0, 10);
                        if (Gametiles[randomx][randomy] == null) {
                            Gametiles[randomx][randomy] = new Traps(randomx, randomy, "TNT", false);
                            break;
                        }
                    }
                }
                for (int i = 0; i < 10; i++) {

                    while (true) {
                        int randomx = random.nextInt(0, 10);
                        int randomy = random.nextInt(0, 10);
                        if (Gametiles[randomx][randomy] == null) {
                            Gametiles[randomx][randomy] = new Traps(randomx, randomy, "MST", true);
                            break;
                        }
                    }
                }
                for (int i = 0; i < 10; i++) {

                    while (true) {
                        int randomx = random.nextInt(0, 10);
                        int randomy = random.nextInt(0, 10);
                        if (Gametiles[randomx][randomy] == null) {
                            Gametiles[randomx][randomy] = new Traps(randomx, randomy, "BMB", true);
                            break;
                        }
                    }
                }


                // ------SPIN--------
                while (true) {
                    int randomx = random.nextInt(0, 10);
                    int randomy = random.nextInt(0, 10);
                    if (Gametiles[randomx][randomy] == null) {
                        Gametiles[randomx][randomy] = new Spin(randomx, randomy, "SPN", false);
                        break;
                    }
                }

                for (int i = 0; i < 3; i++) {
                    while (true) {
                        int randomx = random.nextInt(0, 10);
                        int randomy = random.nextInt(0, 10);
                        if (Gametiles[randomx][randomy] == null) {
                            Gametiles[randomx][randomy] = new HPBlocks(randomx, randomy, "HP+", false);
                            break;
                        }
                    }

                }


                //------------------------GAME STARTS-------------------------------------------


                while (!Gameover) {
                    savegame(Gametiles);

                    {
                        //creating home bases
                        if (Gametiles[Player1.home_y][Player1.home_x] == null) {
                            Gametiles[Player1.home_y][Player1.home_x] = new HomeBases("   ", false, Player1.home_x, Player1.home_y);
                        } else if (Gametiles[Player2.home_y][Player2.home_x] == null) {
                            Gametiles[Player2.home_y][Player2.home_x] = new HomeBases("   ", false, Player2.home_x, Player2.home_y);
                        }
                    }

                    if (Turn % 2 == 1) { // PL1 turn
                        System.out.println(Player2.getLastTurnAction());

                        if (DarkmodeIsOn) {
                            DarkmodePrint(Player1);
                        } else {
                            print(Player1);
                        }

                        String Choice = input.nextLine();
                        if (Choice.equals("logs") || Choice.equals("LOGS")) {
                            System.out.println(BLUE_BRIGHT + Logs.getLog() + RESET);
                        } else if (Choice.equals("darkmode") || Choice.equals("DARKMODE")) {
                            if (DarkmodeIsOn) {
                                DarkmodeIsOn = false;
                            } else {
                                DarkmodeIsOn = true;
                            }
                        } else if ( Choice.equals("A") || Choice.equals("D") || Choice.equals("W") || Choice.equals("S") ||
                                Choice.equals("AD") || Choice.equals("DD") || Choice.equals("WD") || Choice.equals("SD") ||
                                Choice.equals("AJ") || Choice.equals("DJ") || Choice.equals("WJ") || Choice.equals("SJ") ||
                                Choice.equals("AT") || Choice.equals("DT") || Choice.equals("WT") || Choice.equals("ST") ||
                                Choice.equals("a") || Choice.equals("d") || Choice.equals("w") || Choice.equals("s") ||
                                Choice.equals("ad") || Choice.equals("dd") || Choice.equals("wd") || Choice.equals("sd") ||
                                Choice.equals("aj") || Choice.equals("dj") || Choice.equals("wj") || Choice.equals("sj") ||
                                Choice.equals("at") || Choice.equals("dt") || Choice.equals("wt") || Choice.equals("st") ) {
                            Player1.play(Gametiles, Choice, Player2);
                            Logs.AddLog(Player1.getLastTurnAction());
                            Turn++;
                        }


                    } else if (Turn % 2 == 0) { // PL2 Turn

                        System.out.println(Player1.getLastTurnAction());

                        if (DarkmodeIsOn) {
                            DarkmodePrint(Player2);
                        } else {
                            print(Player2);
                        }
                        String Choice = input.nextLine();
                        if (Choice.equals("logs" ) || Choice.equals("LOGS")) {
                            System.out.println(BLUE_BRIGHT + Logs.getLog() + RESET);
                        } else if (Choice.equals("darkmode") || Choice.equals("DARKMODE")) {
                            if (DarkmodeIsOn) {
                                DarkmodeIsOn = false;
                            } else {
                                DarkmodeIsOn = true;
                            }
                        } else if ( Choice.equals("A") || Choice.equals("D") || Choice.equals("W") || Choice.equals("S") ||
                                Choice.equals("AD") || Choice.equals("DD") || Choice.equals("WD") || Choice.equals("SD") ||
                                Choice.equals("AJ") || Choice.equals("DJ") || Choice.equals("WJ") || Choice.equals("SJ") ||
                                Choice.equals("AT") || Choice.equals("DT") || Choice.equals("WT") || Choice.equals("ST") ||
                                Choice.equals("a") || Choice.equals("d") || Choice.equals("w") || Choice.equals("s") ||
                                Choice.equals("ad") || Choice.equals("dd") || Choice.equals("wd") || Choice.equals("sd") ||
                                Choice.equals("aj") || Choice.equals("dj") || Choice.equals("wj") || Choice.equals("sj") ||
                                Choice.equals("at") || Choice.equals("dt") || Choice.equals("wt") || Choice.equals("st") ){
                            Player2.play(Gametiles, Choice, Player1);
                            Logs.AddLog(Player2.getLastTurnAction());
                            Turn++;
                        }


                    }

                    // End game condition
                    if (Player1.getHP() <= 0 || Player2.getHP() <= 0 || Player1.getScore() >= 100 || Player2.getScore() >= 100) {
                        Gameover = true;
                        if (Player1.getHP() <= 0) {
                            System.out.println("PL1 died. PL2 Victory.");
                            break;
                        } else if (Player1.getScore() >= 100) {
                            System.out.println("PL1 reached +100 scores. PL1 Victory");
                            break;
                        }
                        if (Player2.getHP() <= 0) {
                            System.out.println("PL2 died. PL1 Victory.");
                            break;
                        } else if (Player2.getScore() >= 100) {
                            System.out.println("PL2 reached +100 scores. PL2 Victory");
                            break;
                        }

                    }

                }



            case 2:
                Player1 = new Player(9, 0, "PL1", false, 0, 5, 6, 3, 3, 9, 0);
                Player2 = new Player(0, 9, "PL2", false, 0, 5, 6, 3, 3, 0, 9);
                LoadGametilesAndPlayers(Gametiles , Player1 , Player2);
                Gameover = false;
                int newturn = 1;
                LoadTurn(newturn);


                while (!Gameover) {
                    savegame(Gametiles);

                    {
                        //creating home bases
                        if (Gametiles[Player1.home_y][Player1.home_x] == null) {
                            Gametiles[Player1.home_y][Player1.home_x] = new HomeBases("   ", false, Player1.home_x, Player1.home_y);
                        } else if (Gametiles[Player2.home_y][Player2.home_x] == null) {
                            Gametiles[Player2.home_y][Player2.home_x] = new HomeBases("   ", false, Player2.home_x, Player2.home_y);
                        }
                    }

                    if (newturn % 2 == 1) { // PL1 turn
                        System.out.println(Player2.getLastTurnAction());

                        if (DarkmodeIsOn) {
                            DarkmodePrint(Player1);
                        } else {
                            print(Player1);
                        }

                        String Choice = input.nextLine();
                        if (Choice.equals("logs") || Choice.equals("LOGS")) {
                        } else if (Choice.equals("darkmode") || Choice.equals("DARKMODE")) {
                            if (DarkmodeIsOn) {
                                DarkmodeIsOn = false;
                            } else {
                                DarkmodeIsOn = true;
                            }
                        } else if ( Choice.equals("A") || Choice.equals("D") || Choice.equals("W") || Choice.equals("S") ||
                                Choice.equals("AD") || Choice.equals("DD") || Choice.equals("WD") || Choice.equals("SD") ||
                                Choice.equals("AJ") || Choice.equals("DJ") || Choice.equals("WJ") || Choice.equals("SJ") ||
                                Choice.equals("AT") || Choice.equals("DT") || Choice.equals("WT") || Choice.equals("ST") ||
                                Choice.equals("a") || Choice.equals("d") || Choice.equals("w") || Choice.equals("s") ||
                                Choice.equals("ad") || Choice.equals("dd") || Choice.equals("wd") || Choice.equals("sd") ||
                                Choice.equals("aj") || Choice.equals("dj") || Choice.equals("wj") || Choice.equals("sj") ||
                                Choice.equals("at") || Choice.equals("dt") || Choice.equals("wt") || Choice.equals("st") ) {
                            Player1.play(Gametiles, Choice, Player2);
                            newturn++;
                        }


                    } else if (newturn % 2 == 0) { // PL2 Turn

                        System.out.println(Player1.getLastTurnAction());

                        if (DarkmodeIsOn) {
                            DarkmodePrint(Player2);
                        } else {
                            print(Player2);
                        }
                        String Choice = input.nextLine();
                        if (Choice.equals("logs" ) || Choice.equals("LOGS")) {
                        } else if (Choice.equals("darkmode") || Choice.equals("DARKMODE")) {
                            if (DarkmodeIsOn) {
                                DarkmodeIsOn = false;
                            } else {
                                DarkmodeIsOn = true;
                            }
                        } else if ( Choice.equals("A") || Choice.equals("D") || Choice.equals("W") || Choice.equals("S") ||
                                Choice.equals("AD") || Choice.equals("DD") || Choice.equals("WD") || Choice.equals("SD") ||
                                Choice.equals("AJ") || Choice.equals("DJ") || Choice.equals("WJ") || Choice.equals("SJ") ||
                                Choice.equals("AT") || Choice.equals("DT") || Choice.equals("WT") || Choice.equals("ST") ||
                                Choice.equals("a") || Choice.equals("d") || Choice.equals("w") || Choice.equals("s") ||
                                Choice.equals("ad") || Choice.equals("dd") || Choice.equals("wd") || Choice.equals("sd") ||
                                Choice.equals("aj") || Choice.equals("dj") || Choice.equals("wj") || Choice.equals("sj") ||
                                Choice.equals("at") || Choice.equals("dt") || Choice.equals("wt") || Choice.equals("st") ){
                            Player2.play(Gametiles, Choice, Player1);
                            newturn++;
                        }


                    }

                    // End game condition
                    if (Player1.getHP() <= 0 || Player2.getHP() <= 0 || Player1.getScore() >= 100 || Player2.getScore() >= 100) {
                        Gameover = true;
                        if (Player1.getHP() <= 0) {
                            System.out.println("PL1 died. PL2 Victory.");
                            break;
                        } else if (Player1.getScore() >= 100) {
                            System.out.println("PL1 reached +100 scores. PL1 Victory");
                            break;
                        }
                        if (Player2.getHP() <= 0) {
                            System.out.println("PL2 died. PL1 Victory.");
                            break;
                        } else if (Player2.getScore() >= 100) {
                            System.out.println("PL2 reached +100 scores. PL2 Victory");
                            break;
                        }

                    }

                }


            case 3:
                System.exit(0);
                break;

            default:
                System.out.println("wrong input , try again");
                new Main();
        }



    }

    @Override
    public void print(Player player) {

        System.out.println("╔═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╗");
        for (int i = 0; i < Gametiles.length; i++) {
            System.out.print("║");
            for (int j = 0; j < Gametiles[i].length; j++) {
                if (Gametiles[i][j] == null) {
                    System.out.print("     ║");
                } else {
                    switch (Gametiles[i][j].getClass().getSimpleName()) {
                        case "Player":

                            System.out.print(" " + WHITE_BACKGROUND + BLACK + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "Treasure":

                            System.out.print(" " + GREEN_BRIGHT + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "walls":

                            System.out.print(" " + YELLOW + Gametiles[i][j] + RESET + " ║");
                        case "Traps": {
                            if (Gametiles[i][j].toString().equals("TNT")) {
                                System.out.print(" " + RED_BRIGHT + Gametiles[i][j] + RESET + " ║");
                            } else if (Gametiles[i][j].toString().equals("BMB")) {
                                System.out.print(" " + RED_BRIGHT + Gametiles[i][j] + RESET + " ║");
                            } else if (Gametiles[i][j].toString().equals("MST")) {
                                System.out.print(" " + RED_BRIGHT + Gametiles[i][j] + RESET + " ║");

                            }
                        }
                        break;
                        case "Spin":
                            System.out.print(" " + BLUE_BRIGHT + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "HomeBases":
                            System.out.print(" " + BLACK_BRIGHT_BACKGROUND + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "Portal":
                            System.out.print(" " + CYAN_BRIGHT + BLACK + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "HPBlocks":
                            System.out.print(" " + GREEN_BACKGROUND + Gametiles[i][j] + RESET + " ║");
                            break;



                    }

                }
            }
            System.out.println();
            if (i < Gametiles.length - 1) {
                System.out.println("╠═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╣");
            }
        }
        System.out.println("╚═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╝");

        System.out.println("PL1" + " Score: " + Player1.getScore() + " | " + "PL2" + " Score: " + Player2.getScore());
        System.out.println("PL1" + " HP: " + RED_BRIGHT + Player1.getHP() + RESET + " | " + "PL2" + " HP: " + RED_BRIGHT + Player2.getHP() + RESET);
        System.out.println("PL1" + " Abilities -> " + Player1.getAbilities() + "\nPL2" + " Abilities -> " + Player2.getAbilities());
        System.out.println("------------- Turn: " + Turn + " " + BLUE_BRIGHT + player + RESET + "'s Turn , Choose an action -------------");
        System.out.println("W. Move Up - A. Move Left - S. Move Down - D. Move Right - D. Destruction - J. Long Jump - T. Spawn Trap");
        System.out.println("in order to use your abilities first Enter the Direction key then the key representing the ability (e.g., DT)");
        System.out.println("enter \"logs\" to view logs");
        System.out.println("enter \"darkmode\" to use dark mode key");


    }

    public boolean HasEnoughDistance(int y, int x, Player player) {
        if (Abs(player.getY() - y) > 4 || Abs(player.getX() - x) > 4) {
            return true;
        } else {
            return false;
        }

    }


    @Override
    public void DarkmodePrint(Player player) {


        System.out.println("╔═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╗");
        for (int i = 0; i < Gametiles.length; i++) {
            System.out.print("║");
            for (int j = 0; j < Gametiles[i].length; j++) {
                if (HasEnoughDistance(i, j, player)) {
                    System.out.print(" ??? ║");
                } else {

                    if (Gametiles[i][j] == null) {
                        System.out.print("     ║");
                    } else {
                        switch (Gametiles[i][j].getClass().getSimpleName()) {
                            case "Player":

                                System.out.print(" " + WHITE_BACKGROUND + BLACK + Gametiles[i][j] + RESET + " ║");
                                break;
                            case "Treasure":

                                System.out.print(" " + GREEN_BRIGHT + Gametiles[i][j] + RESET + " ║");
                                break;
                            case "walls":

                                System.out.print(" " + YELLOW + Gametiles[i][j] + RESET + " ║");
                            case "Traps": {
                                if (Gametiles[i][j].toString().equals("TNT")) {
                                    System.out.print(" " + RED_BRIGHT + Gametiles[i][j] + RESET + " ║");
                                } else if (Gametiles[i][j].toString().equals("BMB")) {
                                    System.out.print(" " + RED_BRIGHT + Gametiles[i][j] + RESET + " ║");
                                } else if (Gametiles[i][j].toString().equals("MST")) {
                                    System.out.print(" " + RED_BRIGHT + Gametiles[i][j] + RESET + " ║");

                                }
                            }
                            break;
                            case "Spin":
                                System.out.print(" " + BLUE_BRIGHT + Gametiles[i][j] + RESET + " ║");
                                break;
                            case "HomeBases":
                                System.out.print(" " + BLACK_BRIGHT_BACKGROUND + Gametiles[i][j] + RESET + " ║");
                                break;
                            case "Portal":
                                System.out.print(" " + CYAN_BRIGHT + BLACK + Gametiles[i][j] + RESET + " ║");
                                break;

                            case "HPBlocks":
                                System.out.print(" " + GREEN_BACKGROUND + Gametiles[i][j] + RESET + " ║");
                                break;


                        }

                    }
                }
            }
            System.out.println();
            if (i < Gametiles.length - 1) {
                System.out.println("╠═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╣");
            }
        }
        System.out.println("╚═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╝");

        System.out.println("PL1" + " Score: " + Player1.getScore() + " | " + "PL2" + " Score: " + Player2.getScore());
        System.out.println("PL1" + " HP: " + RED_BRIGHT + Player1.getHP() + RESET + " | " + "PL2" + " HP: " + RED_BRIGHT + Player2.getHP() + RESET);
        System.out.println("PL1" + " Abilities -> " + Player1.getAbilities() + "\nPL2" + " Abilities -> " + Player2.getAbilities());
        System.out.println("------------- Turn: " + Turn + " " + BLUE_BRIGHT + player + RESET + "'s Turn , Choose an action -------------");
        System.out.println("W. Move Up - A. Move Left - S. Move Down - D. Move Right - D. Destruction - J. Long Jump - T. Spawn Trap");
        System.out.println("in order to use your abilities first Enter the Direction key then the key representing the ability (e.g., DT)");
        System.out.println("enter \"logs\" to view logs");
        System.out.println("enter \"darkmode\" to use dark mode key");


    }


    public int Abs(int number) {
        if (number < 0) {
            return ((-1) * number);
        } else {
            return number;
        }
    }
    public void savegame(Object[][] Gametiles){


        //save gametiles
        try {
            File myfile = new File("gametiles.txt");
            FileWriter myfilewriter = new FileWriter(myfile);
            if(myfile.exists()){
                for (int i = 0; i < 10; i++) {
                    for (int j = 0; j < 10; j++) {

                        if(Gametiles[i][j] instanceof Entity){
                            myfilewriter.write(Gametiles[i][j].toString());
                        }
                        else if ( Gametiles[i][j] == null){
                            myfilewriter.write("null");
                        }


                        if((i+j)!=18){
                            myfilewriter.write("\n");
                        }
                    }



                }
            }
            else {
                myfile.createNewFile();
                System.out.println("game tiles file created");
            }
            myfilewriter.close();

        }catch (IOException e){
            e.printStackTrace();
            System.out.println("IOException : " + e.getMessage());
        }

        //save turn


        try {

            File myfile = new File("turn.txt");
            FileWriter myfilewriter = new FileWriter(myfile);
            if(myfile.exists()){
                myfilewriter.write(String.valueOf(Turn));
            }
            else {
                myfile.createNewFile();
                myfilewriter.write(String.valueOf(Turn));
                System.out.println(" turns file created");
            }
            myfilewriter.close();



        }catch (IOException e){
            e.printStackTrace();
            System.out.println("IOException : " + e.getMessage());
        }
        try {

            File myfile = new File("players.txt");
            FileWriter myfilewriter = new FileWriter(myfile);

            if(myfile.exists()) {

                //player1
                myfilewriter.write(String.valueOf(Player1.getX()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getY()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getScore()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getHP()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getLongJumpCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getDestructionCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getSpawnTrapCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getHome_x()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getHome_y()));
                myfilewriter.write("\n");

                //player2
                myfilewriter.write(String.valueOf(Player2.getX()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getY()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getScore()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getHP()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getLongJumpCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getDestructionCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getSpawnTrapCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getHome_x()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getHome_y()));
                myfilewriter.write("\n");
            }else {
                myfile.createNewFile();

                //player1
                myfilewriter.write(String.valueOf(Player1.getX()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getY()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getScore()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getHP()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getLongJumpCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getDestructionCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getSpawnTrapCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getHome_x()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player1.getHome_y()));
                myfilewriter.write("\n");

                //player2
                myfilewriter.write(String.valueOf(Player2.getX()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getY()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getScore()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getHP()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getLongJumpCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getDestructionCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getSpawnTrapCount()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getHome_x()));
                myfilewriter.write("\n");
                myfilewriter.write(String.valueOf(Player2.getHome_y()));
                myfilewriter.write("\n");

                System.out.println(" players file created");


            }

            myfilewriter.close();


        }catch (IOException e){
            e.printStackTrace();
            System.out.println("IOException : " + e.getMessage());
        }


    }
    public void LoadGametilesAndPlayers(Object[][] Gametiles , Player player1 , Player player2) {
        try {
            File myfile = new File("players.txt");
            Scanner myfilereader = new Scanner(myfile);
            while (myfilereader.hasNextLine()) {
                // Player 1
                int X1 = Integer.parseInt(myfilereader.nextLine());
                int Y1 = Integer.parseInt(myfilereader.nextLine());
                int Score1 = Integer.parseInt(myfilereader.nextLine());
                int hp1 = Integer.parseInt(myfilereader.nextLine());
                int lj1 = Integer.parseInt(myfilereader.nextLine());
                int d1 = Integer.parseInt(myfilereader.nextLine());
                int t1 = Integer.parseInt(myfilereader.nextLine());
                int home_x1 = Integer.parseInt(myfilereader.nextLine());
                int home_y1 = Integer.parseInt(myfilereader.nextLine());
                player1.setX(X1);
                Player1.setY(Y1);
                player1.setScore(Score1);
                player1.setHP(hp1);
                player1.setLongJumpCount(lj1);
                player1.setDestructionCount(d1);
                player1.setSpawnTrapCount(t1);
                player1.setHome_x(home_x1);
                player1.setHome_y(home_y1);

                // Player 2
                int X2 = Integer.parseInt(myfilereader.nextLine());
                int Y2 = Integer.parseInt(myfilereader.nextLine());
                int Score2 = Integer.parseInt(myfilereader.nextLine());
                int hp2 = Integer.parseInt(myfilereader.nextLine());
                int lj2 = Integer.parseInt(myfilereader.nextLine());
                int d2 = Integer.parseInt(myfilereader.nextLine());
                int t2 = Integer.parseInt(myfilereader.nextLine());
                int home_x2 = Integer.parseInt(myfilereader.nextLine());
                int home_y2 = Integer.parseInt(myfilereader.nextLine());
                player2.setX(X2);
                Player2.setY(Y2);
                player2.setScore(Score2);
                player2.setHP(hp2);
                player2.setLongJumpCount(lj2);
                player2.setDestructionCount(d2);
                player2.setSpawnTrapCount(t2);
                player2.setHome_x(home_x2);
                player2.setHome_y(home_y2);

                // Recreate players

                Gametiles[Y1][X1] = Player1;
                Gametiles[Y2][X2] = Player2; // Corrected to place player2 in their own position
            }

            myfilereader.close();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException: " + e.getMessage());
        }

        try {
            File myfile = new File("gametiles.txt");
            Scanner myfilereader = new Scanner(myfile);
            if (myfilereader.hasNextLine()) {
                int homebase_count = 0;
                int portal_count = 0;

                int prt1x = 0, prt1y = 0, prt2x = 0, prt2y = 0;
                for (int i = 0; i < 10; i++) {
                    for (int j = 0; j < 10; j++) {
                        String tileType = myfilereader.nextLine(); // Read the tile type once per position
                        switch (tileType) {
                            case "null":
                                Gametiles[i][j] = null;
                                break;
                            case "BWL":
                                Gametiles[i][j] = new walls(j, i, "BWL", true);
                                break;
                            case "UWL":
                                Gametiles[i][j] = new walls(j, i, "UWL", false);
                                break;
                            case "MST":
                                Gametiles[i][j] = new Traps(j, i, "MST", true);
                                break;
                            case "BMB":
                                Gametiles[i][j] = new Traps(j, i, "BMB", true);
                                break;
                            case "TNT":
                                Gametiles[i][j] = new Traps(j, i, "TNT", false);
                                break;
                            case "   ":
                                if (homebase_count == 0) {
                                    Gametiles[i][j] = new HomeBases("   ", false, 9, 0);
                                    homebase_count++;
                                } else if (homebase_count == 1) {
                                    Gametiles[i][j] = new HomeBases("   ", false, 0, 9);
                                }
                                break;
                            case "PL1":
                            case "PL2":
                                // Players are already placed
                                break;
                            case "PRT":
                                if (portal_count == 0) {
                                    prt1y = i;
                                    prt1x = j;
                                    portal_count++;
                                } else if (portal_count == 1) {
                                    prt2y = i;
                                    prt2x = j;
                                    Gametiles[prt1y][prt1x] = new Portal(prt1y, prt1x, prt2y, prt2x, "PRT", false);
                                    Gametiles[prt2y][prt2x] = new Portal(prt2y, prt2x, prt1y, prt1x, "PRT", false);
                                }
                                break;
                            case "SPN":
                                Gametiles[i][j] = new Spin(j, i, "SPN", false);
                                break;
                            case "TRS":
                                Gametiles[i][j] = new Treasure(j, i, "TRS", false);
                                break;
                            case "HP+":
                                Gametiles[i][j] = new HPBlocks(j, i, "HP+", false);
                                break;
                            default:
                                throw new IllegalArgumentException("Unexpected value: " + tileType);
                        }
                    }
                }
            }
            myfilereader.close();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException: " + e.getMessage());
        }
    }
    public void LoadTurn(int tempturn1){
        try {

            File myfile = new File("turn.txt");
            Scanner myfilereader = new Scanner(myfile);
            int tempturn = 0;
            if(myfilereader.hasNextLine()){
                tempturn = Integer.parseInt(myfilereader.nextLine());
                tempturn1=tempturn;
            }


        }catch (IOException e){
            e.printStackTrace();
            System.out.println("IOException : " + e.getMessage());
        }


    }





}
