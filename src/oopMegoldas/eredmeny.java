package oopMegoldas;

public class eredmeny {
    private int eredmeny;
    private int sdb;
    private int kdb;
    private int jdb;

    public int getEredmeny() {
        return eredmeny;
    }

    public int getSdb() {
        return sdb;
    }

    public int getKdb() {
        return kdb;
    }

    public int getJdb() {
        return jdb;
    }

    public eredmeny(int sdb, int kdb, int jdb,int eredmeny) {
        this.eredmeny = eredmeny > 0 ? eredmeny : 100;
        this.sdb = sdb > 0 ? sdb : 1;
        this.kdb = kdb > 0 ? kdb : 1;
        this.jdb = jdb > 0 ? jdb : 1;
    }
    
    
}
