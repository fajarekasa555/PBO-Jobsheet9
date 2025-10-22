package interfacelatihan;

public class Mahasiswa {
    protected String nama;

    public Mahasiswa(String nama){
        this.nama = nama;
    }

    public void kuliahDiKampus(){
        System.out.println("Aku Mahasiswa, namaku " + this.nama + "\nAku sedang kuliah di kampus.");
    }
}
