package oopMegoldas;

public class piac {
    public static void main(String[] args) {
        vasarlas v1 = new vasarlas();
        eredmeny[] eredmenyek = v1.szazAllatSzazArany();
        tombKiiras(eredmenyek);
        ellenorzes(eredmenyek);
    }

    private static void tombKiiras(eredmeny[] eredmenyek) {
        for (int i = 0; i < eredmenyek.length; i++) {
            System.out.printf("sdb: %d, kdb: %d, jdb: %d, eredmény: %d\n",eredmenyek[i].getSdb(),eredmenyek[i].getKdb(),
                    eredmenyek[i].getJdb(),eredmenyek[i].getEredmeny());
        }
    }
    
    private static void ellenorzes(eredmeny[] eredmenyek) {
        System.out.println("Ellenörzés:");
        for (int i = 0; i < eredmenyek.length; i++) {
            if (eredmenyek[i].getSdb()+eredmenyek[i].getKdb()+eredmenyek[i].getJdb() == 100) {
                 System.out.printf("%d (sdb) + %d (kdb) + %d (jdb) = %d\n",eredmenyek[i].getSdb(),eredmenyek[i].getKdb(),
                    eredmenyek[i].getJdb(),eredmenyek[i].getEredmeny());
            }
        }
    }
}
