public class prisonTest {
    public static void main(String[] args) {
        // ================================
        // Latihan 1 Bagian 1 
        // ================================
        Prisoner twitch = new Prisoner();
        twitch.name = "Twitch";
        twitch.height = 1.73;
        twitch.sentence = 3;
        System.out.println(twitch);

        Prisoner bubba = new Prisoner();
        bubba.name = "Bubba";
        bubba.height = 2.08;
        bubba.sentence = 4;
        System.out.println(bubba);

        System.out.println("=== Latihan 1 Bagian 1 ===");
        System.out.println("Prisoner 1: " + twitch.name + " | " + twitch.height + "m | " + twitch.sentence + " years" +" | Alamat memori " +twitch);
        System.out.println("Prisoner 2: " + bubba.name + " | " + bubba.height + "m | " + bubba.sentence + " years" +" | Alamat memori " +bubba);
        System.out.println();

        // ================================
        // Latihan 1 Bagian 2 
        // ================================
        System.out.println("Latihan 1 Bagian 2:");
        System.out.println("Apakah bubba == twitch? " + (bubba == twitch)); // false

        // Samakan properti twitch agar sama dengan bubba
        twitch.name = "Bubba";
        twitch.height = 2.08;
        twitch.sentence = 4;

        System.out.println("Apakah bubba == twitch setelah properti sama? " + (bubba == twitch)); // tetap false
        System.out.println();

        // ================================
        // Latihan 2
        // ================================
        Prisoner bubba2 = new Prisoner();
        bubba2.name = "Bubba";
        bubba2.height = 2.08;
        bubba2.sentence = 4;

        Prisoner twitch2 = new Prisoner();
        twitch2.name = "Twitch";
        twitch2.height = 1.73;
        twitch2.sentence = 3;

        System.out.println("Latihan 2:");
        System.out.println("Apakah bubba2 == twitch2? " + (bubba2 == twitch2)); // false

        // Ubah referensi
        bubba2 = twitch2;
        System.out.println("Apakah bubba2 == twitch2 setelah bubba2 = twitch2? " + (bubba2 == twitch2)); // true
        System.out.println("Nama bubba2 sekarang: " + bubba2.name); // Twitch
        System.out.println();

        // =======================
        // Camera
        // =======================

        Camera remote1 = new Camera();
        Camera remote2 = new Camera();

        remote1.play();
        remote2.play();
        System.out.println();

        Camera remote3 = new Camera();
        Camera remote4 = remote3;

        remote3.play();
        remote4.stop();
        System.out.println();

        Camera remote5 = new Camera();
        Camera remote6 = remote5;

        remote5.play();
        remote6.menu();
        System.out.println();

        // ==============
        // TV
        // ==============
        TV tv1 = new TV();
        tv1.menu();
        System.out.println();

        // BUBBA
        bubba.name = "Bubba";
        bubba.think();

    }
}