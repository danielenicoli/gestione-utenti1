import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestioneUtenti gestione = new GestioneUtenti();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Utenti registrati ===");
        gestione.stampaUtenti();

        System.out.println("\n=== Utenti maggiorenni ===");
        gestione.stampaMaggiorenni();

        System.out.println("\nEtà media: " + gestione.etaMedia());

        // --- Registrazione nuovo utente ---
        System.out.println("\n--- Registrazione nuovo utente ---");
        System.out.print("Cognome: "); String cognome = sc.nextLine();
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("Data di nascita (YYYY-MM-DD): "); LocalDate dataNascita = LocalDate.parse(sc.nextLine());
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Password: "); String password = sc.nextLine();

        Utente nuovo = new Utente(cognome, nome, dataNascita, email, password);
        if (gestione.salvaUtente(nuovo)) {
            System.out.println("Utente registrato con successo!");
        }

        // --- Login ---
        System.out.println("\n--- Login ---");
        System.out.print("Email: "); String loginEmail = sc.nextLine();
        System.out.print("Password: "); String loginPwd = sc.nextLine();

        Utente uLoggato = gestione.login(loginEmail, loginPwd);
        if (uLoggato != null) {
            System.out.println("Benvenuta/o " + uLoggato.getNome() + "!");
        } else {
            System.out.println("Email o password errati");
        }

        // --- Login solo maggiorenni ---
        System.out.println("\n--- Login maggiorenni ---");
        System.out.print("Email: "); loginEmail = sc.nextLine();
        System.out.print("Password: "); loginPwd = sc.nextLine();

        Utente uMag = gestione.loginMaggiorenni(loginEmail, loginPwd);
        if (uMag != null) {
            System.out.println("Benvenuta/o " + uMag.getNome() + "!");
        } else {
            System.out.println("Email/password errati o utente minorenne");
        }

        sc.close();
    }
}