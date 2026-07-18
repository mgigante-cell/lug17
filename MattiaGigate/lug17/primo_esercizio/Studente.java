package primo_esercizio;

import java.time.LocalDate;
import java.util.Objects;

public class Studente extends Persona implements IdoneitaSportiva{

    private static final int ETA_MIN = 5; 
    private static final int ETA_MAX = 14;
    public static final int ANNO_MIN_CONSENTITO = ANNO_CORRENTE - ETA_MAX;
    public static final int ANNO_MAX_CONSENTITO = ANNO_CORRENTE - ETA_MIN;

    private final String matricola;
    private ClasseScolastica classeScolastica;

    private int annoRilascioCertificato;
    private String cognomeMedico;

    private static int progressivoMatricola = 0;

    public Studente(String nome, String cognome, LocalDate dataNascita, ClasseScolastica classeScolastica) {
        super(nome, cognome, dataNascita);

        validaCoerenzaEtaClasse(dataNascita, classeScolastica);
        
        this.classeScolastica = classeScolastica;
        this.classeScolastica.incrementaIscritti();
        this.matricola = generaMatricola(dataNascita.getYear(), classeScolastica.getSezione()); 
    }

    private void validaCoerenzaEtaClasse(LocalDate dataNascita, ClasseScolastica classeScolastica) {
        int eta = ANNO_CORRENTE - dataNascita.getYear();
    
        int etaMinimaPerClasse = classeScolastica.getAnno().getValoreNumeric() + 4; 
        
        if (eta < etaMinimaPerClasse) 
            throw new IllegalArgumentException("Incongruenza d'età: un bambino di " + eta + 
                                               " anni è troppo piccolo per frequentare il " + 
                                               classeScolastica.getAnno() + "° anno scolastico.");
    }

    public ClasseScolastica getClasseScolastica() { return classeScolastica; }
    public void setClasseScolastica(ClasseScolastica classeScolastica) { this.classeScolastica = classeScolastica; }
    public String getMatricola() { return matricola; }

    private String generaMatricola(int annoNascita, Sezione sezione) {
    int ultimeDueCifreAnno = annoNascita % 100;

    if (progressivoMatricola > 999) 
        throw new IllegalStateException(
            "Raggiunto il limite massimo di 1000 immatricolazioni (000-999) per l'intera scuola."
        );
    
    int progressivoAssegnato = progressivoMatricola;
    progressivoMatricola++;
    
    return String.format("%02d%03d%s", ultimeDueCifreAnno, progressivoAssegnato, sezione.name());
}

    @Override
    public void registraCertificatoMedico(int annoRilascio, String cognomeMedico) {
        int annoMinimo = ANNO_CORRENTE - IdoneitaSportiva.VALIDITA_ANNI_CERTIFICATO;

        if (annoRilascio > ANNO_CORRENTE || annoRilascio < annoMinimo) 
            throw new IllegalArgumentException("Anno di rilascio del certificato non valido.");
        
        if (cognomeMedico == null || cognomeMedico.isBlank()) 
            throw new IllegalArgumentException("Il cognome del medico non può essere vuoto.");
    
        this.annoRilascioCertificato = annoRilascio;
        this.cognomeMedico = cognomeMedico.trim();
    }
    @Override
    public int getAnnoRilascioCertificato() { return annoRilascioCertificato; }

    @Override
    public String getCognomeMedico() { return cognomeMedico; }

    @Override
    protected boolean isAnnoNascitaValido(int anno) { return anno >= ANNO_MIN_CONSENTITO && anno <= ANNO_MAX_CONSENTITO; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Studente studente = (Studente) o;
        return Objects.equals(matricola, studente.matricola);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricola);
    }

    @Override
    public String toString() {
        String infoPalestra = (annoRilascioCertificato != 0) 
            ? " | Certificato Medico: " + annoRilascioCertificato + " (Dr. " + cognomeMedico + ")" 
            : " | No attività palestra";
            
        return "[STUDENTE] Matricola: " 
        + matricola + " | " + super.toString() 
        + " | Classe: " + classeScolastica + infoPalestra;
    }
}
