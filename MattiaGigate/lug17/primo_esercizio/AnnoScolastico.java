package primo_esercizio;

public enum AnnoScolastico {
        PRIMO(1), 
        SECONDO(2), 
        TERZO(3), 
        QUARTO(4), 
        QUINTO(5);

        private final int anno;

        AnnoScolastico(int anno) {
            this.anno = anno;
        }

        public int getValoreNumeric() { return anno; }

        @Override
        public String toString() {
            return String.valueOf(anno);
        }
    }