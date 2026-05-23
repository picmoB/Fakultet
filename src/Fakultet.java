import java.util.Collections;

public class Fakultet {
    public static void main(String[] args) {
        Student student01 = new Student("Duje", "Dujić", 32, 123, 2);
        Student student02 = new Student("Ante", "Antić", 27, 321, 4);

        Profesor profesor01 = new Profesor("Stipe", "Stipić", 45, "informatika", 1000);
        Profesor profesor02 = new Profesor("Frane", "Franić", 42, "informatika", 2000);

//        System.out.println(student01);
//        System.out.println(student02);
//        System.out.println(profesor01);
//        System.out.println(profesor02);

        Main ispisOsoba = new Main();
        ispisOsoba.getOsobe().add(student01);
        ispisOsoba.getOsobe().add(student02);
        ispisOsoba.getOsobe().add(profesor01);
        ispisOsoba.getOsobe().add(profesor02);

        Collections.sort(ispisOsoba.getOsobe());
        for (Osoba o : ispisOsoba.getOsobe()) {
            System.out.println(o);
        }
    }
}
