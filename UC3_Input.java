import java.util.Scanner;

class UC3_Input {

    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter slot (1-9): ");
        return sc.nextInt();
    }

    public static void main(String[] args) {
        int slot = getUserInput();
        System.out.println("Selected slot: " + slot);
    }
}
