package primo_esercizio;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    private static final Set<Persona> registroScuola = new LinkedHashSet<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Caricamento dei dati iniziali (classi, studenti e docenti di default)
        popolaDatiDefault();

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
                    System.out.println("\nProgramma terminato. Arrivederci!");
                    inEsecuzione = false;
                }
                default -> System.out.println("Opzione non valida. Riprova con un numero da 1 a 7.");
            }
        }
    }

    private static void popolaDatiDefault() {
        try {
            // Recupero dei primi valori disponibili negli Enum per evitare crash
            AnnoScolastico primoAnno = AnnoScolastico.values()[0];
            AnnoScolastico secondoAnno = AnnoScolastico.values().length > 1 ? AnnoScolastico.values()[1] : primoAnno;
            
            Sezione sezioneA = Sezione.valueOf("A");
            Sezione sezioneB = Sezione.valueOf("B");
            
            Materia materiaDefault = Materia.values()[0];

            // Creazione e registrazione automatica delle classi nella mappa interna di ClasseScolastica
            ClasseScolastica classe1A = ClasseScolastica.of(primoAnno, sezioneA);
            ClasseScolastica classe2B = ClasseScolastica.of(secondoAnno, sezioneB);

            // Studenti di default
            Studente s1 = new Studente("Mario", "Rossi", LocalDate.of(Studente.ANNO_MIN_CONSENTITO, 1, 1), classe1A);
            Studente s2 = new Studente("Anna", "Bianchi", LocalDate.of(Studente.ANNO_MAX_CONSENTITO, 1, 1), classe2B);
            
            registroScuola.add(s1);
            registroScuola.add(s2);

            // Docenti di default
            Docente d1 = new Docente("Giuseppe", "Verdi", LocalDate.of(Docente.ANNO_MIN_CONSENTITO, 1, 1), materiaDefault);
            Docente d2 = new Docente("Maria", "Bruni", LocalDate.of(Docente.ANNO_MAX_CONSENTITO - 5, 1, 1), materiaDefault);

            registroScuola.add(d1);
            registroScuola.add(d2);

        } catch (Exception e) {
            System.out.println("AVVISO: Impossibile caricare alcuni dati di default (" + e.getMessage() + ").");
        }
    }

    private static void menu() {
        System.out.println("\nMENU GESTIONALE");
        System.out.println("1. Inserisci uno Studente");
        System.out.println("2. Inserisci un Docente");
        System.out.println("3. Inserisci un Socio del Club di Pallavolo (Esterno)");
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
            int annoNascita = leggiInteroCompreso(
                    "Anno di nascita (" + Studente.ANNO_MIN_CONSENTITO + "-" + Studente.ANNO_MAX_CONSENTITO + "): ",
                    Studente.ANNO_MIN_CONSENTITO, Studente.ANNO_MAX_CONSENTITO);
            LocalDate dataNascita = LocalDate.of(annoNascita, 1, 1);

            System.out.println("Seleziona la classe:");
            AnnoScolastico[] anni = AnnoScolastico.values();

            for (int i = 0; i < anni.length; i++) 
                System.out.println((i + 1) + ". " + anni[i]);
            
            int choiceAnno = leggiInteroCompreso("Scelta (numero): ", 1, anni.length);
            AnnoScolastico annoScolastico = anni[choiceAnno - 1];

            Sezione sezione = leggiEnum("Sezione (A, B, C, D): ", Sezione.class);

            ClasseScolastica classeScolastica = ClasseScolastica.of(annoScolastico, sezione);
            Studente studente = new Studente(nome, cognome, dataNascita, classeScolastica);

            try {
                int annoCertificato = leggiIntero("Anno rilascio certificato medico (0 se assente): ");
                if (annoCertificato != 0) {
                    String medico = leggiStringaNonVuota("Cognome del medico: ");
                    studente.registraCertificatoMedico(annoCertificato, medico);
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("AVVISO: Certificato medico non valido (" + e.getMessage() + "). Lo studente verrà registrato senza certificato.");
            }

            if (registroScuola.add(studente))
                System.out.println("ESITO: Studente iscritto con successo! Matricola: " + studente.getMatricola());
            else 
                System.out.println("ESITO: Fallito. Uno studente con la matricola " + studente.getMatricola() + " è già presente.");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("ESITO: Fallito. " + e.getMessage());
        }
    }

    private static void inserisciDocente() {
        System.out.println("\nNUOVA ASSUNZIONE DOCENTE");
        try {
            String nome = leggiStringaNonVuota("Nome: ");
            String cognome = leggiStringaNonVuota("Cognome: ");
            int annoNascita = leggiInteroCompreso(
                    "Anno di nascita (" + Docente.ANNO_MIN_CONSENTITO + "-" + Docente.ANNO_MAX_CONSENTITO + "): ",
                    Docente.ANNO_MIN_CONSENTITO, Docente.ANNO_MAX_CONSENTITO);
            LocalDate dataNascita = LocalDate.of(annoNascita, 1, 1);

            System.out.println("Seleziona la materia:");
            Materia[] materie = Materia.values();

            for (int i = 0; i < materie.length; i++) 
                System.out.println((i + 1) + ". " + materie[i]);

            int sceltaMateria = leggiInteroCompreso("Scelta (numero): ", 1, materie.length);
            Materia materia = materie[sceltaMateria - 1];

            Docente docente = new Docente(nome, cognome, dataNascita, materia);

            if (registroScuola.add(docente))
                System.out.println("ESITO: Docente registrato con successo! (ID: " + docente.getId() + ")");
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
            int annoNascita = leggiIntero("Anno di nascita (1970-2020): ");
            LocalDate dataNascita = LocalDate.of(annoNascita, 1, 1);

            int annoCertificato = leggiIntero("Anno rilascio certificato medico: ");
            String medico = leggiStringaNonVuota("Cognome del medico: ");

            IscrittoClub socio = new IscrittoClub(nome, cognome, dataNascita, annoCertificato, medico);

            if (registroScuola.add(socio)) {
                System.out.println("ESITO: Socio esterno iscritto al club! (ID: " + socio.getId() + ")");
            } else {
                System.out.println("ESITO: Fallito. Questo socio è già presente nel database.");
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
                if (socio instanceof Studente && socio.getAnnoRilascioCertificato() == 0) continue;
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
            if (!input.isEmpty()) return input;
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

    private static int leggiInteroCompreso(String prompt, int min, int max) {
        while (true) {
            int valore = leggiIntero(prompt);
            if (valore >= min && valore <= max) {
                return valore;
            }
            System.out.println("Inserisci un numero compreso tra " + min + " e " + max + ".");
        }
    }

    private static <T extends Enum<T>> T leggiEnum(String prompt, Class<T> enumClass) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNext()) {
                String input = scanner.next().toUpperCase().trim();
                scanner.nextLine();
                try {
                    return Enum.valueOf(enumClass, input);
                } catch (IllegalArgumentException e) {
                    System.out.print("Scelta non valida. Opzioni permesse: ");
                    for (T constEnum : enumClass.getEnumConstants()) {
                        System.out.print(constEnum.name() + " ");
                    }
                    System.out.println();
                }
            }
        }
    }
}