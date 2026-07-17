package primo_esercizio;

import java.time.LocalDate;
import java.util.Objects;

public class Docente extends Persona {
    public static final int ANNO_MIN_CONSENTITO = 1965;
    public static final int ANNO_MAX_CONSENTITO = 1995;
    
    private Materia materia;

    public Docente(String nome, String cognome, LocalDate dataNascita, Materia materia) {
        super(nome, cognome, dataNascita);
        this.materia = materia;
    }

    public Materia getMateria() { return materia; }
    public void setMateria(Materia materia) { 
        Objects.requireNonNull(materia, "La materia non può essere nulla");

        this.materia = materia; 
    }

    @Override
    protected boolean isAnnoNascitaValido(int anno) { return anno >= ANNO_MIN_CONSENTITO && anno <= ANNO_MAX_CONSENTITO; }

    @Override
    public String toString() {
        return "[DOCENTE] " + super.toString() + " | Insegna: " + materia;
    }
}
