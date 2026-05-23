import java.util.*;
//Muhammad Faiz Najmuddin
//255150707111013

class Player {
    String nama;
    int tinggiBadan; 
    int beratBadan;  
    public Player(String nama, int tinggiBadan, int beratBadan) {
        this.nama        = nama;
        this.tinggiBadan = tinggiBadan;
        this.beratBadan  = beratBadan;
    }

    @Override
    public String toString() {
        return String.format("%-12s | Tinggi: %3d cm | Berat: %2d kg", nama, tinggiBadan, beratBadan);
    }
}

public class TugasPraktikum {

    
    static ArrayList<Player> buatTimA() {
        ArrayList<Player> tim = new ArrayList<>();
        tim.add(new Player("A-Pemain1",  168, 50));
        tim.add(new Player("A-Pemain2",  170, 60));
        tim.add(new Player("A-Pemain3",  165, 56));
        tim.add(new Player("A-Pemain4",  168, 55));
        tim.add(new Player("A-Pemain5",  172, 60));
        tim.add(new Player("A-Pemain6",  170, 70));
        tim.add(new Player("A-Pemain7",  169, 66));
        tim.add(new Player("A-Pemain8",  165, 56));
        tim.add(new Player("A-Pemain9",  171, 72));
        tim.add(new Player("A-Pemain10", 166, 56));
        return tim;
    }

    static ArrayList<Player> buatTimB() {
        ArrayList<Player> tim = new ArrayList<>();
        tim.add(new Player("B-Pemain1",  170, 66));
        tim.add(new Player("B-Pemain2",  167, 60));
        tim.add(new Player("B-Pemain3",  165, 59));
        tim.add(new Player("B-Pemain4",  166, 58));
        tim.add(new Player("B-Pemain5",  168, 58));
        tim.add(new Player("B-Pemain6",  175, 71));
        tim.add(new Player("B-Pemain7",  172, 68));
        tim.add(new Player("B-Pemain8",  171, 68));
        tim.add(new Player("B-Pemain9",  168, 65));
        tim.add(new Player("B-Pemain10", 169, 60));
        return tim;
    }

   
    static void cetakDaftar(ArrayList<Player> tim, String judul) {
        System.out.println("\n  [ " + judul + " ]");
        System.out.println("  " + "─".repeat(52));
        for (int i = 0; i < tim.size(); i++) {
            System.out.printf("  %2d. %s%n", i + 1, tim.get(i));
        }
    }

    static void soal1a(ArrayList<Player> timA, ArrayList<Player> timB) {
        
        System.out.println("║  SOAL 1a  Sorting berdasarkan TINGGI BADAN          ║");
       

       
        ArrayList<Player> sortA = new ArrayList<>(timA);
        ArrayList<Player> sortB = new ArrayList<>(timB);

        Comparator<Player> byTinggi = Comparator.comparingInt(p -> p.tinggiBadan);

        
        Collections.sort(sortA, byTinggi);
        Collections.sort(sortB, byTinggi);
        cetakDaftar(sortA, "Tim A  Tinggi Badan ASCENDING (menaik)");
        cetakDaftar(sortB, "Tim B  Tinggi Badan ASCENDING (menaik)");

       
        Collections.sort(sortA, byTinggi.reversed());
        Collections.sort(sortB, byTinggi.reversed());
        cetakDaftar(sortA, "Tim A  Tinggi Badan DESCENDING (menurun)");
        cetakDaftar(sortB, "Tim B  Tinggi Badan DESCENDING (menurun)");
    }

    
    static void soal1b(ArrayList<Player> timA, ArrayList<Player> timB) {
       
        System.out.println("║  SOAL 1b  Sorting berdasarkan BERAT BADAN           ║");
        

        ArrayList<Player> sortA = new ArrayList<>(timA);
        ArrayList<Player> sortB = new ArrayList<>(timB);

        Comparator<Player> byBerat = Comparator.comparingInt(p -> p.beratBadan);

        Collections.sort(sortA, byBerat);
        Collections.sort(sortB, byBerat);
        cetakDaftar(sortA, "Tim A — Berat Badan ASCENDING (menaik)");
        cetakDaftar(sortB, "Tim B — Berat Badan ASCENDING (menaik)");

        Collections.sort(sortA, byBerat.reversed());
        Collections.sort(sortB, byBerat.reversed());
        cetakDaftar(sortA, "Tim A — Berat Badan DESCENDING (menurun)");
        cetakDaftar(sortB, "Tim B — Berat Badan DESCENDING (menurun)");
    }

    static void soal1c(ArrayList<Player> timA, ArrayList<Player> timB) {
        
        System.out.println("║  SOAL 1c — Nilai Maks & Min Tinggi dan Berat Badan   ║");
       

        Comparator<Player> byTinggi = Comparator.comparingInt(p -> p.tinggiBadan);
        Comparator<Player> byBerat  = Comparator.comparingInt(p -> p.beratBadan);

        Player maxTinggiA = Collections.max(timA, byTinggi);
        Player minTinggiA = Collections.min(timA, byTinggi);
        Player maxBeratA  = Collections.max(timA, byBerat);
        Player minBeratA  = Collections.min(timA, byBerat);

        Player maxTinggiB = Collections.max(timB, byTinggi);
        Player minTinggiB = Collections.min(timB, byTinggi);
        Player maxBeratB  = Collections.max(timB, byBerat);
        Player minBeratB  = Collections.min(timB, byBerat);

        System.out.println("\n  ── TIM A ──");
        System.out.printf("  Tinggi Maks : %s%n", maxTinggiA);
        System.out.printf("  Tinggi Min  : %s%n", minTinggiA);
        System.out.printf("  Berat  Maks : %s%n", maxBeratA);
        System.out.printf("  Berat  Min  : %s%n", minBeratA);

        System.out.println("\n  ── TIM B ──");
        System.out.printf("  Tinggi Maks : %s%n", maxTinggiB);
        System.out.printf("  Tinggi Min  : %s%n", minTinggiB);
        System.out.printf("  Berat  Maks : %s%n", maxBeratB);
        System.out.printf("  Berat  Min  : %s%n", minBeratB);
    }

    
    static ArrayList<Player> soal1d(ArrayList<Player> timB) {
        
        System.out.println("║  SOAL 1d — Copy Tim B → Tim C (baru)                 ║");
       

       
        ArrayList<Player> timC = new ArrayList<>(timB);
        cetakDaftar(timC, "Tim C — hasil copy dari Tim B");
        System.out.println("\n  Jumlah pemain Tim C : " + timC.size());
        return timC;
    }

    

   
     
    static int hitungDenganBinarySearch(
            ArrayList<Player> sorted,
            int target,
            Comparator<Player> byField,
            java.util.function.ToIntFunction<Player> getVal) {

        
        Player dummy = new Player("DUMMY", target, target);
        int idx = Collections.binarySearch(sorted, dummy, byField);

        if (idx < 0) return 0; 

        // Scan kiri
        int count = 1;
        int kiri = idx - 1;
        while (kiri >= 0 && getVal.applyAsInt(sorted.get(kiri)) == target) {
            count++;
            kiri--;
        }
        // Scan kanan
        int kanan = idx + 1;
        while (kanan < sorted.size() && getVal.applyAsInt(sorted.get(kanan)) == target) {
            count++;
            kanan++;
        }
        return count;
    }

    
    static void soal2a(ArrayList<Player> timA, ArrayList<Player> timB) {
        
        System.out.println("║  SOAL 2a — ArrayList Tim A dan Tim B                 ║");
        
        cetakDaftar(timA, "Tim A (10 pemain)");
        cetakDaftar(timB, "Tim B (10 pemain)");
    }

    
    static void soal2b(ArrayList<Player> timB) {
        
        System.out.println("║  SOAL 2b — Binary Search Tinggi Badan di Tim B       ║");
        ;

        // Wajib sort sebelum Binary Search
        ArrayList<Player> sorted = new ArrayList<>(timB);
        Comparator<Player> byTinggi = Comparator.comparingInt(p -> p.tinggiBadan);
        Collections.sort(sorted, byTinggi);

        System.out.println("\n  List Tim B setelah diurutkan berdasarkan Tinggi Badan:");
        for (int i = 0; i < sorted.size(); i++) {
            System.out.printf("  %2d. %s%n", i + 1, sorted.get(i));
        }

        int[] targets = {168, 160};
        for (int t : targets) {
            int jumlah = hitungDenganBinarySearch(sorted, t, byTinggi, p -> p.tinggiBadan);
            System.out.println("\n  Mencari pemain dengan tinggi " + t + " cm (Tim B):");
            if (jumlah > 0) {
                System.out.println("  → Ditemukan " + jumlah + " pemain dengan tinggi " + t + " cm.");
                // Tampilkan siapa saja
                Player dummy = new Player("D", t, t);
                int idx = Collections.binarySearch(sorted, dummy, byTinggi);
                // temukan batas kiri
                while (idx > 0 && sorted.get(idx - 1).tinggiBadan == t) idx--;
                for (int i = idx; i < sorted.size() && sorted.get(i).tinggiBadan == t; i++) {
                    System.out.println("     • " + sorted.get(i));
                }
            } else {
                System.out.println("  → Tidak ditemukan pemain dengan tinggi " + t + " cm.");
            }
        }
    }


    static void soal2c(ArrayList<Player> timA) {
       ;
        System.out.println(" SOAL 2c — Binary Search Berat Badan di Tim A        ");

        ArrayList<Player> sorted = new ArrayList<>(timA);
        Comparator<Player> byBerat = Comparator.comparingInt(p -> p.beratBadan);
        Collections.sort(sorted, byBerat);

        System.out.println("\n  List Tim A setelah diurutkan berdasarkan Berat Badan:");
        for (int i = 0; i < sorted.size(); i++) {
            System.out.printf("  %2d. %s%n", i + 1, sorted.get(i));
        }

        int[] targets = {56, 53};
        for (int t : targets) {
            int jumlah = hitungDenganBinarySearch(sorted, t, byBerat, p -> p.beratBadan);
            System.out.println("\n  Mencari pemain dengan berat " + t + " kg (Tim A):");
            if (jumlah > 0) {
                System.out.println("  → Ditemukan " + jumlah + " pemain dengan berat " + t + " kg.");
                Player dummy = new Player("D", t, t);
                int idx = Collections.binarySearch(sorted, dummy, byBerat);
                while (idx > 0 && sorted.get(idx - 1).beratBadan == t) idx--;
                for (int i = idx; i < sorted.size() && sorted.get(i).beratBadan == t; i++) {
                    System.out.println("     • " + sorted.get(i));
                }
            } else {
                System.out.println("  → Tidak ditemukan pemain dengan berat " + t + " kg.");
            }
        }
    }


    static void soal2d(ArrayList<Player> timA, ArrayList<Player> timB) {
       
        System.out.println(" SOAL 2d — Pemain Tim A yang cocok di Tim B          ");
      
    

        
        ArrayList<Player> sortedBTinggi = new ArrayList<>(timB);
        ArrayList<Player> sortedBBerat  = new ArrayList<>(timB);

        Comparator<Player> byTinggi = Comparator.comparingInt(p -> p.tinggiBadan);
        Comparator<Player> byBerat  = Comparator.comparingInt(p -> p.beratBadan);

        Collections.sort(sortedBTinggi, byTinggi);
        Collections.sort(sortedBBerat,  byBerat);

        System.out.println("\n  Pemain Tim A yang memiliki kesamaan TINGGI atau BERAT dengan Tim B:\n");

        boolean adaKecocokan = false;

        for (Player pa : timA) {
            
            Player dummy = new Player("D", pa.tinggiBadan, pa.beratBadan);
            int idxTinggi = Collections.binarySearch(sortedBTinggi, dummy, byTinggi);
            int idxBerat  = Collections.binarySearch(sortedBBerat,  dummy, byBerat);

            boolean samaTinggi = (idxTinggi >= 0);
            boolean samaBerat  = (idxBerat  >= 0);

            if (samaTinggi || samaBerat) {
                adaKecocokan = true;
                System.out.printf("  ✓ %s%n", pa);
                if (samaTinggi) {
                    System.out.printf("    → Tinggi %d cm sama dengan pemain Tim B:%n", pa.tinggiBadan);
                    int left = idxTinggi;
                    while (left > 0 && sortedBTinggi.get(left - 1).tinggiBadan == pa.tinggiBadan) left--;
                    for (int i = left; i < sortedBTinggi.size() && sortedBTinggi.get(i).tinggiBadan == pa.tinggiBadan; i++) {
                        System.out.println("       " + sortedBTinggi.get(i));
                    }
                }
                if (samaBerat) {
                    System.out.printf("    → Berat %d kg sama dengan pemain Tim B:%n", pa.beratBadan);
                    int left = idxBerat;
                    while (left > 0 && sortedBBerat.get(left - 1).beratBadan == pa.beratBadan) left--;
                    for (int i = left; i < sortedBBerat.size() && sortedBBerat.get(i).beratBadan == pa.beratBadan; i++) {
                        System.out.println("       " + sortedBBerat.get(i));
                    }
                }
                System.out.println();
            }
        }

        if (!adaKecocokan) {
            System.out.println("  Tidak ada pemain Tim A yang memiliki tinggi atau berat sama dengan Tim B.");
        }
    }

    
    public static void main(String[] args) {

       
        
        System.out.println("    Sorting & Binary Search — Tim Futsal              ");
       ;

        // Inisialisasi data asli (tidak diubah antar soal)
        ArrayList<Player> timA = buatTimA();
        ArrayList<Player> timB = buatTimB();

        
        soal1a(timA, timB);
        soal1b(timA, timB);
        soal1c(timA, timB);
        ArrayList<Player> timC = soal1d(timB);

       
        soal2a(timA, timB);
        soal2b(timB);
        soal2c(timA);
        soal2d(timA, timB);

        
    }
}
