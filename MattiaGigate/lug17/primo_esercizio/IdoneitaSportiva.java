package primo_esercizio;

import java.time.LocalDate;

public interface IdoneitaSportiva {
    int VALIDITA_ANNI_CERTIFICATO = 2;

    void registraCertificatoMedico(int annoRilascio, String cognomeMedico);
    int getAnnoRilascioCertificato();
    String getCognomeMedico();

    default boolean haCertificatoValido() {
        if (getAnnoRilascioCertificato() == 0) return false; 

        int annoCorrente = LocalDate.now().getYear();
        int annoMinimo = annoCorrente - VALIDITA_ANNI_CERTIFICATO;
        
        return getAnnoRilascioCertificato() >= annoMinimo && 
               getAnnoRilascioCertificato() <= annoCorrente;
    }
}