public class Main {
    public static void main(String[] args) {
        Data d = new Data(10, 9, 2026);
        Voo v = new Voo(123, d);

        System.out.println(v.getVoo());        
        System.out.println(v.getData());       
        System.out.println(v.vagas());        
        System.out.println(v.proximoLivre());  

        System.out.println(v.ocupa(1));       
        System.out.println(v.ocupa(1));        
        System.out.println(v.verifica(1));    
        System.out.println(v.verifica(2));     
        System.out.println(v.proximoLivre());  
        System.out.println(v.vagas());         

        System.out.println(v.ocupa(0));        
        System.out.println(v.ocupa(101));      
    }
}
