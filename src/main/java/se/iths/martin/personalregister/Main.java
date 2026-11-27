package se.iths.martin.personalregister;

import java.time.LocalDate;

public class Main {

    static void main() {

        Avdelning it = new Avdelning(1, "IT", "Stockholm");
        IO.println(it.getName());

        Anstalld anna = new Anstalld(1, "Anna", "Lind", "anna@test.com",
                LocalDate.of(2024, 1, 15), it);

        IO.println(anna.getFornamn() + " " + anna.getEfternamn()
                + " jobbar på " + anna.getAvdelning().getName());

        Passerkort kort = new Passerkort(
                1, "0123", LocalDate.of(2024, 1, 5), LocalDate.of(2027, 1, 15)

        );
        anna.setPasserkort(kort);
        IO.println("Annas passerkort: " + anna.getPasserkort().getKortnummer());

        Anstalld erik = new Anstalld(
                2, "Erik", "Sten", "erik@test.com",
                LocalDate.of(2024, 3, 4), it
        );
        IO.println(erik.getFornamn() + " " + erik.getEfternamn()
                + " jobbar på " + erik.getAvdelning().getName());
        if (erik.getPasserkort() == null) { IO.println("Erik har inget passerkort!");
        }

    }
}
