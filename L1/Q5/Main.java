public class Main {
    public static void main(String[] args) {

        Vetor v = new Vetor(2);

        v.insert("a");
        v.insert("b");
        v.insert("c");               
        System.out.println(v.size());  
        System.out.println(v.get(2));  
        System.out.println(v.get(5));  
    }
}
