package ucu.edu.ua.chain;

public class Main {
    public static void main(String[] args) {
        ATM bank = new ATM();

        System.out.println("--- Processing 76 ---");
        bank.process(76); 

        System.out.println("\n--- Processing 213 ---");
        bank.process(213);

        System.out.println("\n--- Processing 27 ---");
        bank.process(27); 
    }
}