public class Automobil extends Vozilo implements Ubrzanje {
    private int brojVrata;

    public Automobil(String marka, int brzina, int brojVrata) {
        super(marka, brzina);
        this.brojVrata = brojVrata;
    }

    @Override
    public void prikaz() {
        super.prikaz();
        System.out.println("Broj vrata: " + brojVrata);
    }

    @Override
    public void povecajBrzinu(int kmh) {
        setBrzina(getBrzina() + kmh);
    }
}
