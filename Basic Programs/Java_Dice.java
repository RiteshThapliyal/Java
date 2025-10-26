public class Java_Dice {
    public static void main(String[] args) {
        int randomNumber = (int) (Math.random() * 6) + 1;
        System.out.println("Random Number: " + randomNumber);

        for (int i = 1; i <= 10; i++) {
            int rNumber = (int) (Math.random() * 6) + 1;
            System.out.println(rNumber);
        }
    }
}
