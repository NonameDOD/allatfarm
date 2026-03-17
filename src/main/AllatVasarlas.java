package main;

public class AllatVasarlas {


    public static void main(String[] args) {
        int sMax = 28;
        int kMax = 98;
        int jMax = 74;
        int db = 0;
        for (int sdb = 1; sdb <= sMax; sdb++) {
            for (int kdb = 1; kdb <= kMax; kdb++) {
                for (int jdb = 1; jdb <= jMax; jdb++) {
                    db++;
                    double eredmeny = (double)7/2*sdb + (double)1/2*kdb + (double)4/3*jdb;
                    if (eredmeny == 100 && (sdb +kdb + jdb == 100)) {
                        System.out.printf("sdb: %d, kdb: %d, jdb: %d, eredmény: %f\n",sdb,kdb,jdb,eredmeny);
                    }
                }
            }
            //double eredmeny = (double)7/2*sdb + 1/2*kdb + 4/3*jdb;
        }
        System.out.println(db);
    }
    
}
