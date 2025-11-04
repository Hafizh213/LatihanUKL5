import java.util.Scanner;

public class Sulit1 {
    public static void main(String[] args) {
        Scanner Nilai = new Scanner(System.in);
        System.out.print("Masukkan jumlah siswa: ");
        int JumlahSiswa = Nilai.nextInt();

            double TotalNilai = 0;
            for (int i = 1; i <= JumlahSiswa; i++) {
                System.out.print("Masukkan nilai siswa ke-" + i + ": ");
                double NilaiSiswa = Nilai.nextDouble();
                TotalNilai += NilaiSiswa;
            }
            
            double rataRata = TotalNilai / JumlahSiswa;
            System.out.printf("Rata-rata nilai siswa adalah: " + rataRata);
        }
    }

