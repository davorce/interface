public class Main {
    public static void main(String[] args) {
        Automobil[] auti = {
                new Automobil("Honda", 200, 5),
                new Automobil("Toyota", 201, 4),
                new Automobil("Nissan", 190, 3)
        };

        Motocikl[] motori = {
                new Motocikl("Honda", 260, "Naked"),
                new Motocikl("Suzuki", 270, "Sport")
        };

        System.out.println("Ispis prije ubrzanja: ");
        for (Automobil auto : auti){
            auto.prikaz();
        }
        for (Motocikl motor : motori){
            motor.prikaz();
        }

        int ubrzanje = 23;

        for (Automobil auto : auti){
            auto.povecajBrzinu(ubrzanje);
        }
        for (Motocikl motor : motori){
            motor.povecajBrzinu(ubrzanje);
        }
        System.out.println("------------------------------");
        System.out.println("Ispis nakon ubrzanja: ");
        for (Automobil auto : auti){
            auto.prikaz();
        }
        for (Motocikl motor : motori){
            motor.prikaz();
        }
    }
}