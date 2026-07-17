package primo_esercizio;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    private static final Set<Persona> registroScuola = new LinkedHashSet<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        popolaDatiDefault(); // dati test

        boolean inEsecuzione = true;

        while (inEsecuzione) {
            menu();
            int scelta = leggiIntero("Scegli un'opzione (1-7): ");

            switch (scelta) {
                case 1 -> inserisciStudente();
                case 2 -> inserisciDocente();
                case 3 -> inserisciSocioClub();
                case 4 -> stampaStudenti();
                case 5 -> stampaDocenti();
                case 6 -> stampaSociClub();
                case 7 -> {
                    System.out.println("\nProgramma terminato");
                    inEsecuzione = false;
                }
                default -> System.out.println("Opzione non valida. Riprova con un numero da 1 a 7.");
            }
        }
    }

    private static void popolaDatiDefault() {
        try {

            for (AnnoScolastico anno : AnnoScolastico.values())
                for (Sezione sezione : Sezione.values())
                    ClasseScolastica.of(anno, sezione);

            ClasseScolastica classe1A = ClasseScolastica.of(AnnoScolastico.PRIMO, Sezione.A);
            ClasseScolastica classe2B = ClasseScolastica.of(AnnoScolastico.SECONDO, Sezione.B);

            Studente s1 = new Studente("Mario", "Rossi", LocalDate.of(Studente.ANNO_MIN_CONSENTITO, 1, 1), classe1A);
            s1.registraCertificatoMedico(Persona.ANNO_CORRENTE - 1, "Mauro");

            Studente s2 = new Studente("Anna", "Bianchi", LocalDate.of(Studente.ANNO_MAX_CONSENTITO - 1, 1, 1),
                    classe2B);

            registroScuola.add(s1);
            registroScuola.add(s2);

            Docente d1 = new Docente("Giuseppe", "Verdi", LocalDate.of(Docente.ANNO_MIN_CONSENTITO, 1, 1),
                    Materia.ITALIANO);
            Docente d2 = new Docente("Maria", "Bruni", LocalDate.of(Docente.ANNO_MAX_CONSENTITO - 5, 1, 1),
                    Materia.MATEMATICA);

            registroScuola.add(d1);
            registroScuola.add(d2);

            IscrittoClub socio1 = new IscrittoClub("Luca", "Gialli", LocalDate.of(1985, 6, 15), Persona.ANNO_CORRENTE,
                    "Guglielmo");
            registroScuola.add(socio1);

        } catch (Exception e) {
            System.out.println("AVVISO: Impossibile caricare alcuni dati di default (" + e.getMessage() + ").");
        }
    }

    private static void menu() {
        System.out.println("\nMENU GESTIONALE");
        System.out.println("1. Inserisci uno Studente");
        System.out.println("2. Inserisci un Docente");
        System.out.println("3. Inserisci un Socio del Club di Pallavolo");
        System.out.println("4. Stampa tutti gli Studenti");
        System.out.println("5. Stampa tutti i Docenti");
        System.out.println("6. Stampa tutti i Soci del Club di Pallavolo");
        System.out.println("7. Chiudi il programma");
    }

    private static void inserisciStudente() {
        System.out.println("\nNUOVA ISCRIZIONE STUDENTE");
        try {
            String nome = leggiStringaNonVuota("Nome: ");
            String cognome = leggiStringaNonVuota("Cognome: ");
            LocalDate dataNascita = leggiDataNascita("Studente", Studente.ANNO_MIN_CONSENTITO,
                    Studente.ANNO_MAX_CONSENTITO);

            ClasseScolastica classeScolastica = selezionaClasse();

            Studente studente = new Studente(nome, cognome, dataNascita, classeScolastica);

            try {
                int annoCertificato = leggiIntero("Anno rilascio certificato medico (0 se assente): ");
                if (annoCertificato != 0) {
                    String medico = leggiStringaNonVuota("Cognome del medico: ");
                    studente.registraCertificatoMedico(annoCertificato, medico);
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("AVVISO: Certificato medico non valido (" + e.getMessage()
                        + "). Lo studente verrà registrato senza certificato.");
            }

            if (registroScuola.add(studente)) {
                System.out.print("ESITO: Studente iscritto con successo. Matricola: " + studente.getMatricola());
                if (studente.getAnnoRilascioCertificato() != 0)
                    System.out.println(
                            "\nGrazie al certificato medico valido, è stato aggiunto automaticamente anche al Club Pallavolo");
                else
                    System.out.println();
            } else
                System.out.println("ESITO: Fallito. Uno studente con la matricola "
                        + studente.getMatricola() + " è già presente.");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("ESITO: Fallito. " + e.getMessage());
        }
    }

    private static ClasseScolastica selezionaClasse() {
        System.out.println("\nSeleziona l'Anno Scolastico:");
        AnnoScolastico[] anni = AnnoScolastico.values();

        for (int i = 0; i < anni.length; i++)
            System.out.println((i + 1) + ". Anno " + anni[i]);

        int sceltaAnno = leggiInteroCompreso("Scelta anno (1-" + anni.length + "): ", 1, anni.length);
        AnnoScolastico annoScolastico = anni[sceltaAnno - 1];

        System.out.println("\nSeleziona la Sezione per l'anno " + annoScolastico + ":");
        Sezione[] sezioni = Sezione.values();

        for (int i = 0; i < sezioni.length; i++) {
            ClasseScolastica classeDisponibile = ClasseScolastica.of(annoScolastico, sezioni[i]);
            int postiLiberi = classeDisponibile.getLimiteIscritti() - classeDisponibile.getIscrittiAttuali();

            System.out.println((i + 1) + ". Sezione " + sezioni[i] + " -> Posti liberi: " + postiLiberi);
        }

        int choiceSezione = leggiInteroCompreso("Scelta sezione (1-" + sezioni.length + "): ", 1, sezioni.length);
        Sezione sezione = sezioni[choiceSezione - 1];

        return ClasseScolastica.of(annoScolastico, sezione);
    }

    private static void inserisciDocente() {
        System.out.println("\nNUOVA ASSUNZIONE DOCENTE");
        try {
            String nome = leggiStringaNonVuota("Nome: ");
            String cognome = leggiStringaNonVuota("Cognome: ");
            LocalDate dataNascita = leggiDataNascita("Docente", Docente.ANNO_MIN_CONSENTITO,
                    Docente.ANNO_MAX_CONSENTITO);

            System.out.println("Seleziona la materia:");
            Materia[] materie = Materia.values();

            for (int i = 0; i < materie.length; i++)
                System.out.println((i + 1) + ". " + materie[i]);

            int sceltaMateria = leggiInteroCompreso("Scelta (numero): ", 1, materie.length);
            Materia materia = materie[sceltaMateria - 1];

            Docente docente = new Docente(nome, cognome, dataNascita, materia);

            if (registroScuola.add(docente))
                System.out.println("ESITO: Docente registrato con successo. (ID: " + docente.getId() + ")");
            else
                System.out.println("ESITO: Fallito. Il docente è già presente nel registro.");

        } catch (IllegalArgumentException e) {
            System.out.println("ESITO: Fallito. " + e.getMessage());
        }
    }

    private static void inserisciSocioClub() {
        System.out.println("\nISCRIZIONE SOCIO CLUB PALLAVOLO (ESTERNO)");
        try {
            String nome = leggiStringaNonVuota("Nome: ");
            String cognome = leggiStringaNonVuota("Cognome: ");
            LocalDate dataNascita = leggiDataNascita("Socio Club", IscrittoClub.ANNO_MIN_CONSENTITO,
                    IscrittoClub.ANNO_MAX_CONSENTITO);

            if (isPersonaGiaPresente(nome, cognome, dataNascita)) {
                System.out.println("ESITO: Fallito. Questa persona è già presente nel database!");
                return; 
            }

            int annoCertificato = leggiIntero("Anno rilascio certificato medico: ");
            String medico = leggiStringaNonVuota("Cognome del medico: ");

            IscrittoClub socio = new IscrittoClub(nome, cognome, dataNascita, annoCertificato, medico);

            if (registroScuola.add(socio)) {
                System.out.println("ESITO: Socio esterno iscritto al club. (ID: " + socio.getId() + ")");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("ESITO: Fallito. " + e.getMessage());
        }
    }

    private static void stampaStudenti() {
        System.out.println("\nELENCO STUDENTI ISCRITTI");
        long count = 0;
        for (Persona p : registroScuola) {
            if (p instanceof Studente) {
                System.out.println(p);
                count++;
            }
        }
        if (count == 0)
            System.out.println("Nessun studente registrato al momento.");
    }

    private static void stampaDocenti() {
        System.out.println("\nELENCO DOCENTI REGISTRATI");
        long count = 0;
        for (Persona p : registroScuola) {
            if (p instanceof Docente) {
                System.out.println(p);
                count++;
            }
        }
        if (count == 0)
            System.out.println("Nessun docente registrato al momento.");
    }

    private static void stampaSociClub() {
        System.out.println("\nELENCO SOCI CLUB PALLAVOLO (INTERNI ED ESTERNI)");
        boolean trovati = false;
        for (Persona p : registroScuola) {
            if (p instanceof SocioClub socio) {
                if (socio instanceof Studente && socio.getAnnoRilascioCertificato() == 0)
                    continue;
                System.out.println(p);
                trovati = true;
            }
        }
        if (!trovati)
            System.out.println("Nessun socio iscritto al club di pallavolo al momento.");
    }

    private static String leggiStringaNonVuota(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty())
                return input;
            System.out.println("L'input non può essere vuoto. Riprova.");
        }
    }

    private static int leggiIntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int valore = scanner.nextInt();
                scanner.nextLine();
                return valore;
            } else {
                System.out.println("Input non valido. Inserisci un numero intero.");
                scanner.nextLine();
            }
        }
    }

    private static LocalDate leggiDataNascita(String tipoUtente, int minAnno, int maxAnno) {
        System.out.println("Data di nascita " + tipoUtente + ":");

        int anno = leggiIntero(" - Anno (" + minAnno + "-" + maxAnno + "): ");
        
        if (anno < minAnno || anno > maxAnno) 
            throw new IllegalArgumentException("L'anno inserito (" + anno + ") non è ammissibile per questa categoria. Inserimento annullato.");

        int mese = leggiInteroCompreso(" - Mese (1-12): ", 1, 12);
        int giorniNelMese = java.time.YearMonth.of(anno, mese).lengthOfMonth();
        int giorno = leggiInteroCompreso(" - Giorno (1-" + giorniNelMese + "): ", 1, giorniNelMese);

        return LocalDate.of(anno, mese, giorno);
    }

    private static int leggiInteroCompreso(String prompt, int min, int max) {
        while (true) {
            int valore = leggiIntero(prompt);
            if (valore >= min && valore <= max) {
                return valore;
            }
            System.out.println("Inserisci un numero compreso tra " + min + " e " + max + ".");
        }
    }

    private static boolean isPersonaGiaPresente(String nome, String cognome, LocalDate dataNascita) {
        for (Persona p : registroScuola)
            if (p.getNome().equalsIgnoreCase(nome) &&
                    p.getCognome().equalsIgnoreCase(cognome) &&
                    p.getDataNascita().equals(dataNascita)) {
                return true;
            }

        return false;
    }
}