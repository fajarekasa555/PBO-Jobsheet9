package interfacelatihan;

public class PascaSarjana extends Mahasiswa implements ICumlaude, IBerprestasi {
    public PascaSarjana(String nama){
        super(nama);
    }

    @Override
    public void lulus(){
        System.out.println("Aku sudah menyelesaikan pendidikan pasca sarjana.");
    }

    @Override
    public void meraihIPKTinggi(){
        System.out.println("Aku meraih predikat cumlaude, IPK ku 4,0.");
    }

    @Override
    public void menjuaraiKompetisi(){
        System.out.println("Aku telah menjuarai kompetisi INTERNASIONAL.");
    }

    @Override
    public void membuatPublikasiIlmiah(){
        System.out.println("Aku telah menerbitkan publikasi ilmiah di jurnal INTERNASIONAL.");
    }
    
}
