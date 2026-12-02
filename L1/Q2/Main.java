public class Main {
    public static void main(String[] args) {
    
    Data data1 = new Data(5,11,2024);
    Data data2 = new Data(20, 10, 2000);

    System.out.println(data1.getDia());
    System.out.println(data2.getAno());
    System.out.println(data1.getMesExtenso());

    Data inv1 = new Data(31, 4, 2026);
    System.out.println(inv1);

    Data copia = data1.clone();
        System.out.println(copia == data1);
        System.out.println(data1.compara(copia));

    }
}
