public class Motocikl extends Vozilo implements Ubrzanje {
    private String tip;

    public Motocikl(String marka, int brzina, String tip) {
        super(marka, brzina);
        this.tip = tip;
    }

    @Override
    public void prikaz() {
        super.prikaz();
        System.out.println("Tip motocikla: " + tip);
    }

    @Override
    public void povecajBrzinu(int kmh) {
        setBrzina(getBrzina() + kmh);
    }
}
