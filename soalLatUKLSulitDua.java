import java.util.Scanner;

public class soalLatUKLSulitDua {
    public static void main(String[] args) {
        Scanner x = new Scanner(System.in);

        System.out.println("Masukkan angka 1");
        int a = x.nextInt();
        System.out.println("Masukkan angka 2");
        int b = x.nextInt();
        System.out.println("Masukkan angka 3");
        int c = x.nextInt();
        System.out.println("Masukkan angka 4");
        int d = x.nextInt();

        int[][] mat1 = {{a, b}, {c, d}};


        System.out.println("Masukkan angka 1");
        int e = x.nextInt();
        System.out.println("Masukkan angka 2");
        int f = x.nextInt();
        System.out.println("Masukkan angka 3");
        int g = x.nextInt();
        System.out.println("Masukkan angka 4");
        int h = x.nextInt();

        int[][] mat2 = {{e, f}, {g, h}};



        int[][] sum = {{(a + e), (b + f)}, {(c + g), (d + h)}};


        System.out.println("Mat1 ");
        System.out.println(mat1[0][0] + " " + mat1 [0][1]);
        System.out.println(mat1[1][0] + " " + mat1 [1][1]);
        System.out.println("Mat2");
        System.out.println(mat2[0][0] + " " + mat1 [0][1]);
        System.out.println(mat2[1][0] + " " + mat1 [1][1]);
        System.out.println("SUm");
        System.out.println(sum[0][0] + " " + mat1 [0][1]);
        System.out.println(sum[1][0] + " " + mat1 [1][1]);
}
}