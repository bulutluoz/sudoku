import java.util.Arrays;
import java.util.List;

public class Main {

    static void main() {
        int[][] sudoku = CozulecekSudoku.sudoku;


        System.out.println("baslangicdaki sudoku " + Methodlar.bosHucrelerArrayiOlustur(sudoku).length + " bos hucreye sahip.");
        Methodlar.sudokuYazdir(sudoku);

        boolean calismayaDevamEt = true;
        int tekrarCalismaSayisi = 0;

        while (calismayaDevamEt){
            int eksikSayiAdedi = Methodlar.bosHucrelerArrayiOlustur(sudoku).length;

            int[][] calisilanSudoku = sudoku;
            int[][] bosHucrelerArrayi = Methodlar.bosHucrelerArrayiOlustur(calisilanSudoku);

            for (int i = 0; i <eksikSayiAdedi ; i++) {

                int satirIndex = bosHucrelerArrayi[i][0];
                int sutunIndex = bosHucrelerArrayi[i][1];
                int grupNo = bosHucrelerArrayi[i][2];

                List<Integer> hucreIcinOlasiSayilarListesi = Methodlar.olasiSayilarListesiBul(calisilanSudoku,satirIndex,sutunIndex,grupNo);

                if (hucreIcinOlasiSayilarListesi.size() == 1) {
                    sudoku[satirIndex][sutunIndex] = hucreIcinOlasiSayilarListesi.get(0);
                }

            }

            int forLoopSonrasiEksikSayiAdedi = Methodlar.bosHucrelerArrayiOlustur(calisilanSudoku).length;

            tekrarCalismaSayisi++;
            if (forLoopSonrasiEksikSayiAdedi == 0){
                System.out.println("Bu is boyle yapilir");
                calismayaDevamEt = false;
            }else if (forLoopSonrasiEksikSayiAdedi == eksikSayiAdedi ){
                System.out.println("Benden bu kadar");
                System.out.println("Eksik hucre sayisi :" + forLoopSonrasiEksikSayiAdedi);
                calismayaDevamEt = false;
            }

        }

        System.out.println("sudoku "+ tekrarCalismaSayisi +" loop sonrasi");
        Methodlar.sudokuYazdir(sudoku);

    }
}
