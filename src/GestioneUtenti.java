import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class GestioneUtenti {
    public static final String SEPARATORE = ";";
    private static final String PERCORSO_UTENTI = "utenti.csv";

    private ArrayList<Utente> utenti;

    public GestioneUtenti() {
        this.utenti = caricaUtenti();
    }

    // Lettura utenti da file CSV
    public ArrayList<Utente> caricaUtenti() {
        ArrayList<Utente> utenti = new ArrayList<>();
        File file = new File(PERCORSO_UTENTI);

        if (!file.exists()) return utenti;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String riga;

            while ((riga = reader.readLine()) != null) {
                String[] campi = riga.split(SEPARATORE);
                if (campi.length >= 5) {
                    String cognome = campi[0].trim();
                    String nome = campi[1].trim();
                    LocalDate dataNascita = LocalDate.parse(campi[2].trim());
                    String email = campi[3].trim();
                    String password = campi[4].trim();
                    utenti.add(new Utente(cognome, nome, dataNascita, email, password));
                }
            }
        }
        catch (IOException e) {
            System.out.println("Errore lettura file: " + e.getMessage());
        }

        return utenti;
    }

    // Scrittura utente in append
    public boolean salvaUtente(Utente u) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PERCORSO_UTENTI, true))) {
            writer.write(u.toCsv());
            writer.newLine();
            utenti.add(u);
            return true;
        } catch (IOException e) {
            System.out.println("Errore scrittura file: " + e.getMessage());
            return false;
        }
    }

    // Stampa utenti
    public void stampaUtenti() {
        for (Utente u : utenti) {
            System.out.println(u);
        }
    }

    // Stampa maggiorenni
    public void stampaMaggiorenni() {
        for (Utente u : utenti) {
            if (u.isMaggiorenne())
                System.out.println(u);
        }
    }

    // Calcola età media
    public double etaMedia() {
        if (utenti.isEmpty()) return 0;
        double somma = 0;
        for (Utente u : utenti) somma += u.getEta();
        return somma / utenti.size();
    }

    // Login generico
    public Utente login(String email, String password) {
        for (Utente u : utenti) {
            if (u.getEmail().equals(email) && u.getPassword().equals(password))
                return u;
        }
        return null;
    }

    // Login solo maggiorenni
    public Utente loginMaggiorenni(String email, String password) {
        for (Utente u : utenti) {
            if (u.getEmail().equals(email) && u.getPassword().equals(password) && u.isMaggiorenne())
                return u;
        }
        return null;
    }
}