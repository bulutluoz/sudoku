import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Methodlar {
    public static List<Integer> sayilar = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9));

    public static void sudokuYazdir(int[][] sudoku){
        for (int i = 0; i < sudoku.length; i++) {
            if (i%3 == 0) System.out.println("________________________");
            for (int j = 0; j <sudoku[i].length ; j++) {
                if (j%3 == 0) System.out.print("| ");
                System.out.print(sudoku[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("________________________");
    }

    public static int[][] bosHucrelerArrayiOlustur(int[][] sudoku){
        // bos hucre say
        int bosHucreSayisi = 0;
        for (int i = 0; i < sudoku.length; i++) {
            for (int j = 0; j <sudoku[i].length ; j++) {

                if(sudoku[i][j] == 0) bosHucreSayisi++;
            }
        }

        // sayilan bos hucreye gore satir, sutun, grup degerlerinden olusan array olustur
        int[][] bosHucrelerArrayi = new int[bosHucreSayisi][3];
        int bosHucreNo = 0;

            for (int i = 0; i < sudoku.length; i++) {
                for (int j = 0; j <sudoku[i].length ; j++) {

                    if(sudoku[i][j] == 0) {
                        bosHucrelerArrayi[bosHucreNo][0]= i;
                        bosHucrelerArrayi[bosHucreNo][1]= j;
                        bosHucrelerArrayi[bosHucreNo][2]= grupDegeriBul(i,j);
                        bosHucreNo++;
                    }
                }
            }


        return bosHucrelerArrayi;
    }

    public static int grupDegeriBul(int satirNo, int sutunNo) {
        int grupNo = 0;

        switch (satirNo/3){
            case 0 :
                if(sutunNo/3 == 0) grupNo = 1;
                else if (sutunNo/3 == 1) grupNo = 2;
                else grupNo = 3;
                break;
            case 1 :
                if(sutunNo/3 == 0) grupNo = 4;
                else if (sutunNo/3 == 1) grupNo = 5;
                else grupNo = 6;
                break;
            case 2 :
                if(sutunNo/3 == 0) grupNo = 7;
                else if (sutunNo/3 == 1) grupNo = 8;
                else grupNo = 9;
        }
        return grupNo;
    }

    public static List<Integer> gruptakiEksikSayilariBul(int[][] sudoku ,int grupNo){
        List<Integer> gruptakiEksikSayilarListesi = new ArrayList<>();

        int satirBaslangic = 0;
        int satirBitis = 0;
        int sutunBaslangic = 0;
        int sutunBitis = 0;
        // grup satir baslangic ve bitis degerlerini belirle
        switch (grupNo){
            case 1:
               satirBaslangic = 0;
               satirBitis = 2;
               sutunBaslangic = 0;
               sutunBitis = 2;
               break;
            case 2:
                satirBaslangic = 0;
                satirBitis = 2;
                sutunBaslangic = 3;
                sutunBitis = 5;
                break;
            case 3:
                satirBaslangic = 0;
                satirBitis = 2;
                sutunBaslangic = 6;
                sutunBitis = 8;
                break;
            case 4:
                satirBaslangic =3;
                satirBitis = 5;
                sutunBaslangic = 0;
                sutunBitis = 2;
                break;
            case 5:
                satirBaslangic =3;
                satirBitis = 5;
                sutunBaslangic = 3;
                sutunBitis = 5;
                break;
            case 6:
                satirBaslangic =3;
                satirBitis = 5;
                sutunBaslangic = 6;
                sutunBitis = 8;
                break;
            case 7:
                satirBaslangic =6;
                satirBitis = 8;
                sutunBaslangic = 0;
                sutunBitis = 2;
                break;
            case 8:
                satirBaslangic =6;
                satirBitis = 8;
                sutunBaslangic = 3;
                sutunBitis = 5;
                break;
            case 9:
                satirBaslangic =6;
                satirBitis = 8;
                sutunBaslangic = 6;
                sutunBitis = 8;

        }

        // grupta mevcut sayilari bir liste olarak kaydet
        List<Integer> gruptakiSayilarListesi = new ArrayList<>();
        for (int i = satirBaslangic; i <= satirBitis; i++) {
            for (int j = sutunBaslangic; j <= sutunBitis ; j++) {

               gruptakiSayilarListesi.add(sudoku[i][j]);
            }
        }

        // 1 den 9'a kadar tum sayilari gruptaki sayilarla karsilastir
        // grupta olmayan sayilari gruptakiEksikSayilar listesine ekle

        for (int i = 1; i <=9 ; i++) {
            if (!(gruptakiSayilarListesi.contains(i))){
                gruptakiEksikSayilarListesi.add(i);
            }
        }

        return  gruptakiEksikSayilarListesi;
    }

    public static List<Integer> satirdakiEksikSayilariBul(int[][] calisilanSudoku, int satirIndex) {
        List<Integer> satirdakiEksikSayilarListesi = new ArrayList<>();
        List<Integer> satirdaMevcutSayilarListesi = new ArrayList<>();

        // satirdaki mevcut sayilari bul
        for (int i = 0; i <9 ; i++) {
            satirdaMevcutSayilarListesi.add(calisilanSudoku[satirIndex][i]);
        }

        // 1 den 9'a kadar tum sayilari satirdaki mevcut sayilarla karsilastir
        // satirda olmayan sayilari satirdakiEksikSayilar listesine ekle

        for (int i = 1; i <=9 ; i++) {
            if (!(satirdaMevcutSayilarListesi.contains(i))){
                satirdakiEksikSayilarListesi.add(i);
            }
        }

        return  satirdakiEksikSayilarListesi;

    }

    public static List<Integer> sutundakiEksikSayilariBul(int[][] calisilanSudoku, int sutunIndex) {
        List<Integer> sutundakiEksikSayilarListesi = new ArrayList<>();
        List<Integer> sutundaMevcutSayilarListesi = new ArrayList<>();

        // sutundaki mevcut sayilari bul
        for (int i = 0; i <9 ; i++) {
            sutundaMevcutSayilarListesi.add(calisilanSudoku[i][sutunIndex]);
        }

        // 1 den 9'a kadar tum sayilari satirdaki mevcut sayilarla karsilastir
        // satirda olmayan sayilari satirdakiEksikSayilar listesine ekle

        for (int i = 1; i <=9 ; i++) {
            if (!(sutundaMevcutSayilarListesi.contains(i))){
                sutundakiEksikSayilarListesi.add(i);
            }
        }

        return  sutundakiEksikSayilarListesi;

    }

    public static List<Integer> olasiSayilarListesiBul(int[][] calisilanSudoku, int satirIndex, int sutunIndex, int grupNo) {


        // satir, sutun ve grupdaki eksik sayilari bul
        List<Integer> satirIcinOlasiSayilarListesi = satirdakiEksikSayilariBul(calisilanSudoku,satirIndex);
        List<Integer> sutunIcinOlasiSayilarListesi = sutundakiEksikSayilariBul(calisilanSudoku,sutunIndex);
        List<Integer> grupIcinOlasiSayilarListesi = gruptakiEksikSayilariBul(calisilanSudoku,grupNo);

        // kesisim bul
        List<Integer> hucreIcinOlasiSayilarListesi = satirIcinOlasiSayilarListesi;
        hucreIcinOlasiSayilarListesi.retainAll(sutunIcinOlasiSayilarListesi);
        hucreIcinOlasiSayilarListesi.retainAll(grupIcinOlasiSayilarListesi);


        return hucreIcinOlasiSayilarListesi;

    }
}
