package primo_esercizio;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Studente extends Persona implements SocioClub{

    public static final int ETA_MIN = 5; 
    public static final int ETA_MAX = 14;
    public static final int ANNO_CORRENTE = LocalDate.now().getYear();
    public static final int ANNO_MIN_CONSENTITO = ANNO_CORRENTE - ETA_MAX;
    public static final int ANNO_MAX_CONSENTITO = ANNO_CORRENTE - ETA_MIN;

    private final String matricola;
    private ClasseScolastica classeScolastica;

    private int annoRilascioCertificato;
    private String cognomeMedico;

    private static final Map<Integer, Integer> REGISTRO_PROGRESSIVI = new HashMap<>();

    public Studente(String nome, String cognome, LocalDate dataNascita, ClasseScolastica classeScolastica) {
        super(nome, cognome, dataNascita);
        this.classeScolastica.incrementaIscritti();
        this.classeScolastica = classeScolastica;
        this.matricola = generaMatricola(dataNascita.getYear(), classeScolastica.getSezione()); 
    }

    public ClasseScolastica getClasseScolastica() { return classeScolastica; }
    public void setClasseScolastica(ClasseScolastica classeScolastica) { this.classeScolastica = classeScolastica; }
    public String getMatricola() { return matricola; }

    private String generaMatricola(int annoNascita, Sezione sezione) {
        int ultimeDueCifreAnno = annoNascita % 100;

        int progressivo = REGISTRO_PROGRESSIVI.getOrDefault(annoNascita, 0);

        if (progressivo > 999) {
            throw new IllegalStateException(
                "Raggiunto il limite massimo di 1000 immatricolazioni (000-999) per i nati nel " + annoNascita
            );
        }
        
        REGISTRO_PROGRESSIVI.put(annoNascita, progressivo + 1);
        
        return String.format("%02d%03d%s", ultimeDueCifreAnno, progressivo, sezione.name());
    }

    @Override
    public void registraCertificatoMedico(int annoRilascio, String cognomeMedico) {
        if (annoRilascio > 2026 || annoRilascio < 1900) 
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
