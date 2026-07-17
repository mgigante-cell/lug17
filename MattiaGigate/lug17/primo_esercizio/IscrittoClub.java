package primo_esercizio;

import java.time.LocalDate;

public class IscrittoClub extends Persona implements SocioClub { 
    private static final int ETA_MIN_ESTERNO = 18; 
    private static final int ETA_MAX_ESTERNO = 90;
    
    public static final int ANNO_MIN_CONSENTITO = ANNO_CORRENTE - ETA_MAX_ESTERNO;
    public static final int ANNO_MAX_CONSENTITO = ANNO_CORRENTE - ETA_MIN_ESTERNO;

    private int annoRilascioCertificato;
    private String cognomeMedico;

    public IscrittoClub(String nome, String cognome, LocalDate dataNascita, int annoRilascio, String cognomeMedico) {
        super(nome, cognome, dataNascita);
        registraCertificatoMedico(annoRilascio, cognomeMedico);
    }

    @Override
    protected boolean isAnnoNascitaValido(int anno) { return anno >= ANNO_MIN_CONSENTITO && anno <= ANNO_MAX_CONSENTITO; }

    @Override
    public void registraCertificatoMedico(int annoRilascio, String cognomeMedico) {
        int annoMinimo = ANNO_CORRENTE - SocioClub.VALIDITA_ANNI_CERTIFICATO;

        if (annoRilascio > ANNO_CORRENTE || annoRilascio < annoMinimo) 
            throw new IllegalArgumentException("Anno del certificato non coerente con le attività del club.");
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
    public String toString() {
        return "[SOCIO CLUB ESTERNO] " + super.toString() + 
               " | Certificato: " + annoRilascioCertificato + " (Dr. " + cognomeMedico + ")";
    }
}