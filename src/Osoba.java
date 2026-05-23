public abstract class Osoba implements Comparable<Osoba> {
    String ime;
    String prezime;
    int godina;

    public Osoba(String ime, String prezime, int godina) {
        this.ime = ime;
        this.prezime = prezime;
        this.godina = godina;
    }
}
