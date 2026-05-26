
import java.util.Arrays;

public class Board {

    private final int size;

    private final char board[][];

    private final int rowCountX[];
    private final int colCountX[];

    private final int rowCountO[];
    private final int colCountO[];

    private int diagCountX;
    private  int antiDiagCountX;

    private  int diagCountO;
    private  int antiDiagCountO;

    private int moveCount;

    Board(int size){
        this.size = size;
        this.board = new char[size][size];
        this.rowCountO = new int[size];
        this.rowCountX = new int[size];
        this.colCountO = new int[size];
        this.colCountX = new int[size];

        for(int i=0;i<size;i++){
            Arrays.fill(board[i],'-');
        }
    }

    public boolean isValid(Move move){

        int row = move.getRow();
        int col = move.getCol();

        if(row<0 || col<0 || row>=size || col>=size) return false;
        if(board[row][col] != '-') return false;

        return true;
    }

    public void place(Move move){

        int row = move.getRow();
        int col = move.getCol();
        Symbol symbol = move.getPlayer().getSymbol();

        board[row][col] = symbol.toString().charAt(0);
        moveCount++;

        if(symbol == Symbol.X){

            rowCountX[row]++;
            colCountX[col]++;

            if(row == col){
                diagCountX++;
            }

            if(row == size-1-col){
                antiDiagCountX++;
            }

        }else{

            rowCountO[row]++;
            colCountO[col]++;

            if(row == col){
                diagCountO++;
            }

            if(row == size-1-col){
                antiDiagCountO++;
            }

        }

    }

    public boolean isWinner(Move move){

        int row = move.getRow();
        int col = move.getCol();
        Symbol symbol = move.getPlayer().getSymbol();

        if(symbol == Symbol.X){

            return antiDiagCountX == size || diagCountX==size || rowCountX[row] == size || colCountX[col] == size;

        }

        return antiDiagCountO == size || diagCountO==size || rowCountO[row] == size || colCountO[col] == size;
    }

    public boolean isBoardFilled(){

        return moveCount == size*size;
    }

    public void printBoard(){

        for(int i = 0;i<size;i++){
            for(int j = 0;j<size;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }

    }

}
