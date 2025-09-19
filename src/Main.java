import java.util.Arrays;
import java.util.Scanner;
public class Main {
    static boolean isFind(int[] arr,int value){
        for (int i:arr){
           if( i==value){
               return true;
           }
        }
        return false;
    }
    public static void main(String[] args) {
        //Dizideki sayıların harmonik ortalamasını hesaplayan programı yazınız.
        //Harmonik Ortalama formülü : n (eleman sayısı) / elemanların harmonik serisi
        int [] numbers={1,3,4,5,11,6,7};
        double sum=0;
        for (int i=0;i<numbers.length;i++){
            sum+=1.0 /numbers[i];
        }
        double harmony= numbers.length / sum;
        System.out.println("Harmonik Ortalama: " + harmony);
        //Dizideki Elemanların Max ve Min Değerlerini Bulan Program
        int min=numbers[0];
        int max=numbers[0];
        for(int i:numbers){
            if(i<min){
                min=i;
            }if (i>max){
                max=i;
            }
        }
        System.out.println("Minimum Değer " + min);
        System.out.println("Maximum Değer " + max);
        //Dizideki elemanların girilen sayıdan küçük en yakın sayıyı ve en büyük
        // en yakın sayıyı bulan programı yazınız.
       // int[] list = {56, 34, 1, 8, 101, -2, -33};
//        Scanner input=new Scanner(System.in);
//        System.out.print("Bir sayı giriniz: ");
//        int number= input.nextInt();
//        Integer closeMaxNum=null;
//        Integer closeMinNum=null;
//
//        for(int i:list){
//            if(i<number){{
//                if(closeMinNum == null || number-i<number-closeMinNum){
//                    closeMinNum=i;
//                }
//            }
//            }if (i>number){
//                if(closeMaxNum==null || i-number<closeMaxNum-number){
//                    closeMaxNum=i;
//                }
//            }
//
//        }
//        if (closeMinNum != null) {
//            System.out.println("Girilen sayıdan küçük en yakın: " + closeMinNum);
//        } else {
//            System.out.println("Girilen sayıdan küçük değer yok.");
//        }
//
//        if (closeMaxNum != null) {
//            System.out.println("Girilen sayıdan büyük en yakın: " + closeMaxNum);
//        } else {
//            System.out.println("Girilen sayıdan büyük değer yok.");
//        }

        //Pratik - Çok Boyutlu Diziler ile A Harfi Yazdıran Program
//        String [][] letter=new String[6][4];
//        for (int i = 0; i < letter.length; i++) {
//            for (int j = 0; j < letter[i].length; j++) {
//                if (i == 0 || i == 2) {
//                    letter[i][j] = " * ";
//                } else if (j == 0 || j == 3) {
//                    letter[i][j] = " * ";
//                } else {
//                    letter[i][j] = "   ";
//                }
//            }
//        }
//        for (String[] row : letter){
//            for (String col : row){
//                System.out.print(col);
//            }
//            System.out.println();
//        }
        //Çok boyutlu diziler kullanılarak "yıldızlar" ile ekrana "B" harfi yazan programı yazınız.
//        String [][] letter=new String[5][4];
//        for (int i = 0; i < letter.length; i++) {
//            for (int j = 0; j < letter[i].length; j++) {
//                if (i == 0 || i == 2 || i==4) {
//                    letter[i][j] = " * ";
//                } else if (j == 0 || j == 3) {
//                    letter[i][j] = " * ";
//                } else {
//                    letter[i][j] = "   ";
//                }
//            }
//        }
//        for (String[] row : letter){
//            for (String col : row){
//                System.out.print(col);
//            }
//            System.out.println();
//        }


        //Bir sayı dizisindeki tekrar eden çift sayıları belirten bir program
//        int[] list2 = {56,3, 34, 1, 3,8, 101, -2,8, -33,1};
//        int [] doubleArr=new int[list2.length];
//        int startIndex=0;
//        for (int i=0;i<list2.length;i++){
//            for (int k=0;k< list2.length;k++){
//                if((i != k) && (list2[i]==list2[k]) && (list2[i] % 2 == 0)){
//                   if(!isFind(doubleArr,list2[i])){
//                       doubleArr[startIndex++]=list2[i];
//                   }
//                }
//            }
//        }
//        System.out.println("Tekrar eden çift sayılar: ");
//        for (int i = 0; i < doubleArr.length; i++) {
//            if (doubleArr[i] != 0) {
//                System.out.print(doubleArr[i] + " ");
//            }
//        }

        // dizideki elemanları küçükten büyüğe sıralayan programı yazınız.
        // Dizinin boyutunu ve dizinin elemanlarını kullanıcıdan alınız
//        Scanner inp= new Scanner(System.in);
//        System.out.print("Dizinin boyutunu girin: ");
//        int length = inp.nextInt();
//        int[] array=new int[length];
//        for (int i=0;i<length;i++){
//            System.out.print((i + 1) + ". sayıyı girin: ");
//            array[i] = inp.nextInt();
//        }
//        Arrays.sort(array);
//        System.out.println("Sıralı dizi: " + Arrays.toString(array));

        //Java dilinde, dizideki elemanların kaç kez tekrar edildiğini yani frekanslarını
        // bulan programı yazınız.
        // Dizi : [10, 20, 20, 10, 10, 20, 5, 20]
        // Tekrar Sayıları
        // 10 sayısı 3 kere tekrar edildi.
        // 20 sayısı 4 kere tekrar edildi.
        // 5 sayısı 1 kere tekrar edildi.
//        int[] list3 = {56,3, 34, 1, 3,8, 101, -2,8, -33,1,3,56,101,8};
//        int[] checked = new int[list3.length];
//        int startIndex = 0;
//        for (int i=0;i< list3.length;i++){
//            int count = 1;
//            if (!isFind(checked, list3[i])) {
//                for (int j = i + 1; j < list3.length; j++) {
//                    if (list3[i] == list3[j]) {
//                        count++;
//                    }
//                }
//                System.out.println(list3[i] + " sayısı " + count + " kere tekrar edildi.");
//                checked[startIndex++] = list3[i];
//            }
//        }
        Scanner scan = new Scanner(System.in);
        System.out.print("Satır sayısı: ");
        int row = scan.nextInt();
        System.out.print("Sütun sayısı: ");
        int col = scan.nextInt();

        int[][] matrix = new int[row][col];
        System.out.println("Matris elemanlarını girin:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                matrix[i][j] = scan.nextInt();
            }
        }
        int[][] transpose = new int[col][row];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }
        System.out.println("\nMatris:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nTranspoze:");
        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }

    }

    }

