public class Program {
    public static void main(String[] args) {
        Orang andi = new Orang("Andi");
        Hewan kucing = new Kucing();
        Hewan ikan = new Ikan();

        andi.peliharaHewan(kucing);
        andi.ajakPeliharaanJalanJalan();

        andi.peliharaHewan(ikan);
        andi.ajakPeliharaanJalanJalan();
    }
}
