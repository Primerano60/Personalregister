package se.iths.martin.personalregister;

public class Avdelning {

    private int id;
    private String name;
    private String kontorsort;

    public Avdelning(int id, String name, String kontorsort) {
        this.id = id;
        this.name = name;
        this.kontorsort = kontorsort;


    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getKontorsort() {
        return kontorsort;
    }
}
