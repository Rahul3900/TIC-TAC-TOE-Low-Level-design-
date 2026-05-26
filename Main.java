import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        boolean loop = true;
        Scanner sc = new Scanner(System.in);
        System.out.println();
        System.out.println("Welcome to TIC-TAC-TOE game");

        System.out.println();

        System.out.println("This game is a two player game and only one move is allowed at a time." +
                " Players has to choose one Symbol ( X or O) and the player who choose " +
                "Symbol X has to start the game");

        do {
            System.out.println();
            System.out.println("Choose the size of the board: ");
            int size;
            while(true) {

                if(sc.hasNextInt()) {
                    size = sc.nextInt();
                    if (size < 3) {
                        System.out.println("Size cannot be less than 3. Try again");
                        continue;
                    }
                    break;
                } else{
                    System.out.println("Size must be an Integer value. Try again");
                    sc.next();
                }

            }

            System.out.println("Enter Player 1 name: ");
            String name1 = sc.next();
            System.out.println("Enter Player 2 name: ");
            String name2 = sc.next();

            Player p1 = new Player(name1, Symbol.X);
            Player p2 = new Player(name2, Symbol.O);

            Game game = new Game(p1, p2, size,sc);
            game.start();

            System.out.println();
            System.out.println("DO you want to play again?");
            System.out.println("Enter Y for Yes and N for No");
            while (true) {
                String ans = sc.next().toUpperCase();

                if (ans.equals("Y")) {
                    loop = true;
                    break;
                }
                else if (ans.equals("N")) {
                    loop = false;
                    break;
                }
                else {
                    System.out.println("Invalid input! Please enter Y or N");
                }
            }

        }while(loop);

        sc.close();
    }
}