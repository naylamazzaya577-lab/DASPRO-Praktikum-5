package minggu5;

public class MainMahasiswa_21 {

    public static void main(String[] args) {

        Mahasiswa_21[] mhs = {
            new Mahasiswa_21("Ahmad","220101001",2022,78,82),
            new Mahasiswa_21("Budi","220101002",2022,85,88),
            new Mahasiswa_21("Cindy","220101003",2021,90,87),
            new Mahasiswa_21("Dian","220101004",2021,76,79),
            new Mahasiswa_21("Eko","220101005",2023,92,95),
            new Mahasiswa_21("Fajar","220101006",2020,88,85),
            new Mahasiswa_21("Gina","220101007",2023,80,83),
            new Mahasiswa_21("Hadi","220101008",2020,82,84)
        };

        NilaiMahasiswa_21 nm = new NilaiMahasiswa_21();

        int maxUTS = nm.maxUTS(mhs, 0, mhs.length-1);
        int minUTS = nm.minUTS(mhs, 0, mhs.length-1);
        double rataUAS = nm.rataUAS(mhs);

        System.out.println("Nilai UTS Tertinggi (Divide Conquer): " + maxUTS);
        System.out.println("Nilai UTS Terendah (Divide Conquer): " + minUTS);
        System.out.println("Rata-rata Nilai UAS (Brute Force): " + rataUAS);

    }
}