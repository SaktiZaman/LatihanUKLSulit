import java.util.Scanner;

public class soalLatUKLSulitSatu {
    
    public static void main(String[] args) {
        Scanner x = new Scanner(System.in);
        int siswa, start = 1, temp = 0, avg;

        System.out.println("masukkan jumlah siswa: ");
        siswa = x.nextInt();

        while (start <= siswa) {
            System.out.println("masukkan nilai siswa " + start + ": ");
            temp += x.nextInt();
            start++;
        }
        avg = temp / siswa;
        System.out.println("rata-rata nilai siswa: " + avg);
    }
}
