package interfacelatihan;

public class Sarjana extends Mahasiswa implements ICumlaude, IBerprestasi {
    public Sarjana(String nama){
        super(nama);
    }

    @Override
    public void lulus(){
        System.out.println("Aku sudah menyelesaikan pendidikan sarjana.");
    }

    @Override
    public void meraihIPKTinggi(){
        System.out.println("Aku meraih predikat cumlaude IPK ku 3,9.");
    }
    
    @Override
    public void menjuaraiKompetisi(){
        System.out.println("Aku telah menjuarai kompetisi NASIONAL.");
    }

    @Override
    public void membuatPublikasiIlmiah(){
        System.out.println("Aku telah menerbitkan publikasi ilmiah di jurnal NASIONAL.");
    }
}
