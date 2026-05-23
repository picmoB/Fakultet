public class Profesor extends Osoba {
    private String predmet;
    private int placa;

    public Profesor(String ime, String prezime, int godina, String predmet, int placa) {
        super(ime, prezime, godina);
        this.predmet = predmet;
        this.placa = placa;
    }

    @Override
    public String toString() {
        return  "Pozdrav, ja sam " + ime + " " + prezime + " i imam " + godina + ". Predajem " + predmet + ", a plaća mi je " + placa + ".";
    }

    @Override
    public int compareTo(Osoba o) {
        return 0;
    }
}
