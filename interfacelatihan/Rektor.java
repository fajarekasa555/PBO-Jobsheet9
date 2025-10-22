package interfacelatihan;

public class Rektor {
    public void beriSertifikatCumlaude(ICumlaude mahasiswa){
        System.out.println("Saya Rektor, memberikan sertifikat Cumlaude\nSelamat! Anda lulus dengan predikat cumlaude.");
        ((Mahasiswa) mahasiswa).kuliahDiKampus();
        mahasiswa.lulus();
        mahasiswa.meraihIPKTinggi();
        System.out.println("-----------------------------------");
    }

    public void beriSertifikatMawapres(IBerprestasi mahasiswa){
        System.out.println("Saya Rektor, memberikan sertifikat Mawapres\nSelamat! Anda terpilih sebagai mahasiswa berprestasi.");
        ((Mahasiswa) mahasiswa).kuliahDiKampus();
        mahasiswa.menjuaraiKompetisi();
        mahasiswa.membuatPublikasiIlmiah();
        System.out.println("-----------------------------------");
    }
}
