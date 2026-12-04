public class Vetor {
    private int tamanho;
    private String[] vetor;

    public Vetor(int tam){
        this.tamanho = tam;
        this.vetor = new String[tam];
    }

    public void insert(String valor){
        for(int i=0;i<this.tamanho;i++){
            if(this.vetor[i]==null){
            this.vetor[i] = valor;   
            return;            
            }
        }
        
        String novo[] = new String[this.tamanho+1];
        for(int i=0;i<this.tamanho;i++){
            novo[i] = this.vetor[i];
        }
        
        novo[this.tamanho] = valor;           
        this.vetor = novo;
        this.tamanho++;       
    }

    public String get(int posi){
        if(!valida(posi)) return null;
        return this.vetor[posi];            
    }

    public boolean valida(int posi){
        if(posi<0) return false;
        if(posi>=this.tamanho) return false;
        if(vetor[posi]==null) return false;        
        return true;      
    }

    public int size() {
    int cont = 0;
    for (int i=0;i<this.tamanho;i++) {
        if (vetor[i]!=null) cont++;
    }
    return cont;
    }
}
