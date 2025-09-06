package tictactoe;

public class Main {
    public static void main(String[] args) {
        TicTacToeGame ticTacToeGame = new TicTacToeGame();
        ticTacToeGame.setupNewBoard();
        ticTacToeGame.printGame();

        while (!ticTacToeGame.gameFinished) {
            ticTacToeGame.getMoveInput();
            ticTacToeGame.printGame();
            ticTacToeGame.checkGame();
        }
    }
}

