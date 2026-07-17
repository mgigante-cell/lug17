package primo_esercizio;

public interface SocioClub {
    void registraCertificatoMedico(int annoRilascio, String cognomeMedico);
    int getAnnoRilascioCertificato();
    String getCognomeMedico();
}