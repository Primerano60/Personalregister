package se.iths.martin.personalregister;

import java.time.LocalDate;

public class Passerkort {

    private int id;
    private String kortnummer;
    private LocalDate utfardandedatum;
    private LocalDate sistaGiltighetsdatum;

    public Passerkort(int id, String kortnummer, LocalDate utfardandedatum, LocalDate sistaGiltighetsdatum) {
        this.id = id;
        this.kortnummer = kortnummer;
        this.utfardandedatum = utfardandedatum;
        this.sistaGiltighetsdatum = sistaGiltighetsdatum;
    }

    public int getId() {
        return id;
    }

    public String getKortnummer() {
        return kortnummer;
    }

    public LocalDate getUtfardandedatum() {
        return utfardandedatum;
    }

    public LocalDate getSistaGiltighetsdatum() {
        return sistaGiltighetsdatum;
    }
}
