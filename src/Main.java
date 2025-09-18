public class Main {
    public static void main(String[] args) {
        //Dizideki sayıların harmonik ortalamasını hesaplayan programı yazınız.
        //Harmonik Ortalama formülü : n (eleman sayısı) / elemanların harmonik serisi
        int [] numbers={1,3,4,5,6,7};
        double sum=0;
        for (int i=0;i<numbers.length;i++){
            sum+=1.0 /numbers[i];
        }
        double harmony= numbers.length / sum;
        System.out.println("Harmonik Ortalama: " + harmony);


    }
}