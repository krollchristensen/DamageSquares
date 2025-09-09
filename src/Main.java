public class Main {
    public static void main(String[] args) {

        // For-løkke der kører fra 1 til 10
        for (int n = 1; n <= 10; n++) {
            // Beregn "damage" som kvadrattallet
            int damage = n * n;

            // Udskriv beskeden på en fed måde
            System.out.println("⚔️ Attack " + n + " giver " + damage + " damage!");
        }
    }
}
