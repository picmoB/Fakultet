public class Student extends Osoba {
    private int studentID;
    private int godinaStudija;

    public Student(String ime, String prezime, int godina, int studentID, int godinaStudija) {
        super(ime, prezime, godina);
        this.studentID = studentID;
        this.godinaStudija = godinaStudija;
    }

    @Override
    public String toString() {
        return "Pozdrav, ja sam " + ime + " " + prezime + " i imam " + godina + ". Ja sam student s brojem indexa " + studentID + " na " + godinaStudija + ". godini.";
    }

    @Override
    public int compareTo(Osoba o) {
        return 0;
    }
}
