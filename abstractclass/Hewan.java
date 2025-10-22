public abstract class Hewan {
    protected int umur;

    protected Hewan(){
        this.umur = 0;
    }

    public void bertambahumur(){
        this.umur += 1;
    }

    public abstract void bergerak();
}