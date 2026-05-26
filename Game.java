import java.util.Scanner;

public class Game {

    private final Board board;
    private GameStatus status;
    private final Player p1,p2;
    private final Scanner sc;

    Game(Player p1, Player p2, int size, Scanner sc){
         this.board = new Board(size);
         this.p1 = p1;
         this.p2 = p2;
         this.sc = sc;
         status = GameStatus.IN_PROGRESS;
    }

    public void start() {
        System.out.println("GAME STARTED");
        Player curr = p1;
        while(status == GameStatus.IN_PROGRESS){

            System.out.println(curr.getName()+" turn: Symbol: "+curr.getSymbol());
            System.out.println("Enter row and col: ");

            int row, col;
            while (true) {
                System.out.print("Enter row: ");

                if (sc.hasNextInt()) {
                    row = sc.nextInt();
                    break;
                } else {
                    System.out.println("Invalid row! Please enter an integer.");
                    sc.next();
                }
            }

            while (true) {
                System.out.print("Enter column: ");

                if (sc.hasNextInt()) {
                    col = sc.nextInt();
                    break;
                } else {
                    System.out.println("Invalid column! Please enter an integer.");
                    sc.next();
                }
            }

            Move move = new Move(row,col,curr);

            if(!board.isValid(move)){
                System.out.println("Invalid move!! Try again");
                continue;
            }

             board.place(move);
             board.printBoard();

            if(board.isWinner(move)){
                status = GameStatus.WIN;
                System.out.println("The winner is: "+curr.getName());
                break;
            }

            if(board.isBoardFilled()){
                status = GameStatus.DRAW;
                System.out.println("The game ended with draw");
                break;
            }

            if(curr == p1){
                curr = p2;
            }else {
                curr = p1;
            }
        }
    }
}
