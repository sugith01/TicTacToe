import java.util.Scanner;

class Tic_Tac_Toe {
    public static void main(String []args) {
        Scanner sc  = new Scanner(System.in);
        char[][] board = new char[3][3];
        char player ='X';
        boolean Gameover = false;

        //initialize the grid 
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
            }
        }
        
        //MainLoop
        try {
            while(!Gameover) {
                printBoard(board);
                System.out.print("player "+ player +" enter : ");
                int row = sc.nextInt();
                int col = sc.nextInt();
                if(board[row][col] == ' ') {
                    board[row][col] = player;
                    Gameover = won(board, player);
                    if(Gameover) {
                        System.out.println("player "+ player +" has won ");
                    } else {
                        if(player == 'X') {
                            player  = 'O';
                        } else {
                            player = 'X';
                        }
                    }
                } else {
                    System.out.println("Invalid Move!: Try Again");
                }
               
            }
             printBoard(board);
        } 
        catch(Exception e) {
            System.out.println(e);
        }
    }

    public static void printBoard(char[][] board) {
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                System.out.print(board[row][col]+" |");
            }
            System.out.println();
        }
    }

    public static boolean won(char[][] board, char player) {
        //checking row 
        for(int row = 0; row < board.length; row++) {
            if(board[row][0] == player && board[row][1] == player && board[row][2] == player) {
                return true;
            }
        
            //checking col
            for(int col = 0; col < board[row].length; col++ ) {
                if(board[0][col] == player && board[1][col] == player && board[2][col] == player) {
                    return true;
                }
            }
         
            if(board[0][0] == player && board[1][1] == player && board[2][2] == player) {
                return true;
            }

            if(board[0][2] == player && board[1][1] == player && board[2][0] == player) {
                return true;
            }
        }
        return false;
    }
}
