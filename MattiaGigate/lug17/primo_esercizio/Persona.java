package primo_esercizio;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Persona {

    private static int idProgressivo = 0;
    
    protected final int id;
    protected String nome;
    protected String cognome;
    protected final LocalDate dataNascita;

    protected static final int ANNO_CORRENTE = LocalDate.now().getYear();
    protected static final int VALIDITA_ANNI_CERTIFICATO = 5;
    

    public Persona(String nome, String cognome, LocalDate dataNascita){
        Objects.requireNonNull(dataNascita, "La data di nascita non può essere nulla.");
        
        if (!isAnnoNascitaValido(dataNascita.getYear())) {
            throw new IllegalArgumentException(
                "Errore: l'anno di nascita " + dataNascita.getYear() + 
                " non è consentito per la categoria " + this.getClass().getSimpleName() + "."
            );
        }

        this.id = idProgressivo++;
        this.nome = nome.trim();
        this.cognome = cognome.trim();
        this.dataNascita = dataNascita;
    }

    public String getNome() { return nome; }
    public String getCognome() { return cognome; }
    public LocalDate getDataNascita() { return dataNascita; }
    public int getId() { return id; }

    protected abstract boolean isAnnoNascitaValido(int anno);

    @Override
    public String toString() {
        String stampa = "Utente [" + id + "] " 
        + nome + " " 
        + cognome + " - " 
        + dataNascita;
        return stampa;
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || !(o instanceof Persona)) return false;
        Persona persona = (Persona) o;
        return nome.equalsIgnoreCase(persona.nome) && //ho preferito usare questi campi per verificare l'uguaglianza tra due persone per semplificare il controllo dei duplicati
               cognome.equalsIgnoreCase(persona.cognome) &&
               dataNascita.equals(persona.dataNascita);
    }
    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase(), cognome.toLowerCase(), dataNascita);
    }
}
