package interfacelatihan;

public class Program {
    public static void main(String[] args) {
        Rektor pakRektor = new Rektor();

        // Mahasiswa mahasiswaBiasa = new Mahasiswa("Andi");
        Sarjana sarjanaCumlaude = new Sarjana("Budi");
        PascaSarjana masterCumlaude = new PascaSarjana("Citra");

        // pakRektor.beriSertifikatCumlaude(sarjanaCumlaude);
        // pakRektor.beriSertifikatCumlaude(masterCumlaude);

        pakRektor.beriSertifikatMawapres(sarjanaCumlaude);
        pakRektor.beriSertifikatMawapres(masterCumlaude);
    }
}
