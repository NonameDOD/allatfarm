package oopMegoldas;

public class vasarlas {
    private int sMax = 28;
    private int kMax = 98;
    private int jMax = 74;

    public int getsMax() {
        return sMax;
    }

    public int getkMax() {
        return kMax;
    }

    public int getjMax() {
        return jMax;
    }
    

    public eredmeny[] szazAllatSzazArany() {
        eredmeny[] eredmenyek = new eredmeny[3];
        int jodb=0;
        for (int sdb = 1; sdb <= sMax; sdb++) {
            for (int kdb = 1; kdb <= kMax; kdb++) {
                for (int jdb = 1; jdb <= jMax; jdb++) {
                    double eredmeny = (double)7/2*sdb + (double)1/2*kdb + (double)4/3*jdb;
                    if (eredmeny == 100 && (sdb +kdb + jdb == 100)) {
                        eredmenyek[jodb] = new eredmeny(sdb,kdb, jdb,100);
                        
                        jodb++;
                    }
                }
            }
        }
        return eredmenyek;
    }
}
