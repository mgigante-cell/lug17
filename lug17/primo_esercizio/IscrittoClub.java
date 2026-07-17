package primo_esercizio;

import java.time.LocalDate;

public class IscrittoClub extends Persona implements SocioClub { 
    private int annoRilascioCertificato;
    private String cognomeMedico;

    public IscrittoClub(String nome, String cognome, LocalDate dataNascita, int annoRilascio, String cognomeMedico) {
        super(nome, cognome, dataNascita);
        registraCertificatoMedico(annoRilascio, cognomeMedico);
    }

    @Override
    protected boolean isAnnoNascitaValido(int anno) { return anno >= 1970 && anno <= 2020; }

    @Override
    public void registraCertificatoMedico(int annoRilascio, String cognomeMedico) {
        if (annoRilascio > 2026 || annoRilascio < 2020) 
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