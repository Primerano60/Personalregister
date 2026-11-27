package se.iths.martin.personalregister;

import java.time.LocalDate;

public class Anstalld {
    private int id;
    private String fornamn;
    private String efternamn;
    private String epost;
    private LocalDate anstallningsdatum;
    private Avdelning avdelning;
    private Passerkort passerkort;

    public Anstalld(int id, String fornamn, String efternamn, String epost, LocalDate anstallningsdatum, Avdelning avdelning) {
        this.id = id;
        this.fornamn = fornamn;
        this.efternamn = efternamn;
        this.epost = epost;
        this.anstallningsdatum = anstallningsdatum;
        this.avdelning = avdelning;

    }

    public int getId() {
        return id;
    }

    public String getFornamn() {
        return fornamn;
    }

    public String getEfternamn() {
        return efternamn;
    }

    public String getEpost() {
        return epost;
    }

    public LocalDate getAnstallningsdatum() {
        return anstallningsdatum;
    }

    public Avdelning getAvdelning() {
        return avdelning;
    }

    public Passerkort getPasserkort() {
        return passerkort;
    }

    public void setPasserkort(Passerkort passerkort) {
        this.passerkort = passerkort;
    }

}
