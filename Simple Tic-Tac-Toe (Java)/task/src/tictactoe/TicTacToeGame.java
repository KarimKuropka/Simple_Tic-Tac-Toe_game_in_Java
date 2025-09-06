package tictactoe;

import java.util.Scanner;

public class TicTacToeGame{
    char[][] gameState;
    boolean gameFinished;
    int roundNum;
    // array of Ints for row (index 0-2), column (3-5) and diagonal (6,7)
    // used for determining if one player won by adding 'X' (value 88) or '0' (value 79).
    // if one element reaches 264 (3x X) or 237 (3x 0), the game is done
    int[] sums;

    // constructor for the game object, sets the board to 3x3
    public TicTacToeGame(){
        this.gameState = new char[3][3];
        this.gameFinished = false;
        this.roundNum = 1;
        this.sums = new int[] {0,0,0,0,0,0,0,0};
    }

    // sets up a new empty board
    public void setupNewBoard() {
        for (int i = 0; i < 9; i++) {
            gameState[i/3][i%3] = '_';
        }
    }

    // prints the current board
    public void printGame() {
        System.out.println("---------");
        System.out.printf("| %s %s %s |\n", gameState[0][0], gameState[0][1], gameState[0][2]);
        System.out.printf("| %s %s %s |\n", gameState[1][0], gameState[1][1], gameState[1][2]);
        System.out.printf("| %s %s %s |\n", gameState[2][0], gameState[2][1], gameState[2][2]);
        System.out.println("---------");
    }

    // gets the player's move
    public void getMoveInput() {
        int coordRow;
        int coordClm;
        boolean correctInput = false;
        Scanner scanner = new Scanner(System.in);
        String userCoords = scanner.nextLine();

        // ask them as long as there is no correct input
        while (!correctInput) {
            // check if the input consists of two numbers (with Regex)
            if (!userCoords.matches("\\d+ \\d+")) {
                System.out.println("You should enter numbers!");
                userCoords = scanner.nextLine();
            } else {
                // read the input, parse it to ints
                Scanner coordScanner = new Scanner(userCoords);
                coordRow = coordScanner.nextInt();
                coordClm = coordScanner.nextInt();
                // check if the input are real coordinates
                if (coordRow < 1 || coordRow > 3 || coordClm < 1 || coordClm > 3) {
                    System.out.println("Coordinates should be from 1 to 3!");
                    userCoords = scanner.nextLine();
                } else {
                    // check if the field is already occupied
                    if (this.gameState[coordRow-1][coordClm-1] != '_') {
                        System.out.println("This cell is occupied! Choose another one!");
                        userCoords = scanner.nextLine();
                    } else {
                        // make the X or O, depending on round number, do the counting for later analyzing
                        if (this.roundNum % 2 == 1) {
                            this.gameState[coordRow-1][coordClm-1] = 'X';
                            this.sums[coordRow-1] += 'X';
                            this.sums[coordClm-1+3] += 'X';
                            if (coordRow == 2 && coordClm ==2) {
                                this.sums[6] += 'X';
                                this.sums[7] += 'X';
                            } else if (coordRow == 1 && coordClm == 1 || coordRow == 3 && coordClm == 3 ) {
                                this.sums[6] += 'X';
                            } else if (coordRow == 3 && coordClm == 1 || coordRow == 1 && coordClm == 3 ) {
                                this.sums[7] += 'X';
                            }
                        } else {
                            this.gameState[coordRow-1][coordClm-1] = 'O';
                            this.sums[coordRow-1] += 'O';
                            this.sums[coordClm-1+3] += 'O';
                            if (coordRow == 2 && coordClm ==2) {
                                this.sums[6] += 'O';
                                this.sums[7] += 'O';
                            } else if (coordRow == 1 && coordClm == 1 || coordRow == 3 && coordClm == 3 ) {
                                this.sums[6] += 'O';
                            } else if (coordRow == 3 && coordClm == 1 || coordRow == 1 && coordClm == 3 ) {
                                this.sums[7] += 'O';
                            }
                        }
                        // recognize correct input to end the loop, increment round number, close the scanner
                        correctInput = true;
                        // scanner.close();
                    }
                }
            }
        }
    }

    // checks if anyone has already won or if the game is draw at round 9
    public void checkGame() {
        // gets if X or O won (or both)
        boolean winX = checkWin('X');
        boolean winO = checkWin('O' );

        // outputs game state
        if (winX) {
            System.out.println("X wins");
            gameFinished = true;
        } else if (winO) {
            System.out.println("O wins");
            gameFinished = true;
        } else if (roundNum == 9) {
            System.out.println("Draw");
            gameFinished = true;
        } else {
            roundNum++;
        }
    }

    // checks if any element in the sums array equals 3 * X or 3 * 0 and returns a boolean
    public boolean checkWin(char state) {
        boolean hasWon = false;
        for (int sum : this.sums) {
            if (sum == 3 * state) {
                hasWon = true;
                break;
            }
        }
        return hasWon;
    }

}
