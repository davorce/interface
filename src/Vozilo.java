public class Vozilo {
    private String marka;
    private int brzina;

    public Vozilo(String marka, int brzina) {
        this.marka = marka;
        this.brzina = brzina;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public int getBrzina() {
        return brzina;
    }

    public void setBrzina(int brzina) {
        this.brzina = brzina;
    }

    public void prikaz() {
        System.out.println("\nMarka: " + marka + "\nBrzina " + brzina + " km/h");
    }
}
