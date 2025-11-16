import java.time.LocalDate;
import java.time.Period;

public class Utente {
    private String cognome;
    private String nome;
    private LocalDate dataNascita;
    private String email;
    private String password;

    public Utente(String cognome, String nome, LocalDate dataNascita, String email, String password) {
        this.cognome = cognome;
        this.nome = nome;
        this.dataNascita = dataNascita;
        this.email = email;
        this.password = password;
    }

    // Getter
    public String getCognome() { return cognome; }
    public String getNome() { return nome; }
    public LocalDate getDataNascita() { return dataNascita; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    public int getEta() {
        return Period.between(dataNascita, LocalDate.now()).getYears();
    }

    public boolean isMaggiorenne() {
        return getEta() >= 18;
    }

    public String toCsv() {
        return cognome + GestioneUtenti.SEPARATORE + nome + GestioneUtenti.SEPARATORE + dataNascita + GestioneUtenti.SEPARATORE + email + GestioneUtenti.SEPARATORE + password;
    }

    @Override
    public  String toString() {
        return nome + " " +  cognome + " di " + getEta() + " anni - " + email;
    }
}