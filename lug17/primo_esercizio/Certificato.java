package primo_esercizio;

public interface Certificato {
    void registraCertificatoMedico(int annoRilascio, String cognomeMedico);
    
    int getAnnoRilascioCertificato();
    String getCognomeMedico();

    default boolean haCertificatoValido() {
        int annoCorrente = 2026; 
        return getAnnoRilascioCertificato() == annoCorrente || getAnnoRilascioCertificato() == (annoCorrente - 1);
    }
}