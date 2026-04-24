import java.util.Random;

class UC2_Toss {
    public static void main(String[] args) {

        Random rand = new Random();
        int toss = rand.nextInt(2);

        char userSymbol, computerSymbol;

        if (toss == 0) {
            userSymbol = 'X';
            computerSymbol = 'O';
            System.out.println("User plays first.");
        } else {
            userSymbol = 'O';
            computerSymbol = 'X';
            System.out.println("Computer plays first.");
        }

        System.out.println("User: " + userSymbol);
        System.out.println("Computer: " + computerSymbol);
    }
}
