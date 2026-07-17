package primo_esercizio;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ClasseScolastica {
    private final AnnoScolastico anno;
    private final Sezione sezione;
    private final int limiteIscritti = 5; 
    private int iscrittiAttuali = 0; 

    private static final Map<String, ClasseScolastica> CLASSI = new HashMap<>();

    private ClasseScolastica(AnnoScolastico anno, Sezione sezione) {
        this.anno = anno;
        this.sezione = sezione;
    }

    public static ClasseScolastica of(AnnoScolastico anno, Sezione sezione) {
        Objects.requireNonNull(anno, "L'anno scolastico non può essere nullo");
        Objects.requireNonNull(sezione, "La sezione non può essere nulla");

        String chiaveUnique = anno.name() + "_" + sezione.name();
    
        return CLASSI.computeIfAbsent(chiaveUnique, k -> new ClasseScolastica(anno, sezione));
    }

    public void incrementaIscritti() {
        if (iscrittiAttuali >= limiteIscritti) {
            throw new IllegalStateException("La classe " + this + " ha raggiunto il limite massimo di " + limiteIscritti + " iscritti.");
        }
        iscrittiAttuali++;
    }

    public AnnoScolastico getAnno() { return anno; }
    public Sezione getSezione() { return sezione; }
    public int getLimiteIscritti() { return limiteIscritti; }
    public int getIscrittiAttuali() { return iscrittiAttuali; }

    @Override
    public String toString() {
        return anno.toString() + sezione.name();
    }
}