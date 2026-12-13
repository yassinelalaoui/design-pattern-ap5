package org.sid;

public final class Application {
    private Application() {
    }

    public static void main(String[] args) {
        try {
            new Application().start();
        } catch (SecurityException exception) {
            System.out.println(exception.getMessage());
        }
    }

    public void start() {
        System.out.println("Démarrage de l'application bancaire");

        org.sid.metier.BankService bank = new org.sid.metier.BankServiceImpl();
        java.util.Scanner scanner = org.sid.io.ConsoleInput.scanner();

        System.out.print("Code du compte : ");
        long accountCode = scanner.nextLong();
        System.out.print("Solde initial : ");
        double initialBalance = scanner.nextDouble();
        bank.addAccount(new org.sid.metier.Account(accountCode, initialBalance));

        boolean running = true;
        while (running) {
            System.out.print("Opération (V=versement, R=retrait, Q=quitter) : ");
            String operation = scanner.next().trim().toUpperCase(java.util.Locale.ROOT);
            try {
                if ("Q".equals(operation)) {
                    running = false;
                } else if ("V".equals(operation) || "R".equals(operation)) {
                    System.out.print("Montant : ");
                    double amount = scanner.nextDouble();
                    if ("V".equals(operation)) {
                        bank.deposit(accountCode, amount);
                    } else {
                        bank.withdraw(accountCode, amount);
                    }
                    System.out.println("État du compte : " + bank.find(accountCode));
                } else {
                    System.out.println("Opération inconnue.");
                }
            } catch (RuntimeException exception) {
                System.out.println("Erreur : " + exception.getMessage());
            }
        }

        System.out.println("Fin de l'application");
    }
}
