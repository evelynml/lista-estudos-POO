public class VetorOrdenado {
    private String[] vetor;
    private int tamanho;

    public VetorOrdenado(int tam){
        this.tamanho = tam;
        this.vetor = new String[tam];
    }

    public void insert(String nome){
        if(this.size()==this.tamanho){
            String[] novoVet = new String[this.tamanho*2];
            for(int i=0;i<this.size();i++) novoVet[i] = this.vetor[i];
            this.vetor = novoVet;
            this.tamanho = this.tamanho*2;
        }

        int i = this.size() - 1;
        while(i>=0 && this.vetor[i].compareToIgnoreCase(nome)>0){
            this.vetor[i+1] = this.vetor[i];
            i--;
        }
        this.vetor[i+1] = nome;
    }

    public String get(int p){
        if(p<0 || p>=this.vetor.length) return null;
        return this.vetor[p];
    }

    public int size(){
        int size = 0;
        for(int i=0;i<this.tamanho;i++){
            if(this.vetor[i]!=null){
                size++;
            } 
        }return size;
    }

    public VetorOrdenado merge(VetorOrdenado outro){
        VetorOrdenado result = new VetorOrdenado(this.size() + outro.size());
        int i=0;
        int j=0;
        int k=0;
        while(i<this.size() && j<outro.size()){
            if(this.vetor[i].compareToIgnoreCase(outro.vetor[j]) <= 0){
                result.vetor[k] = this.vetor[i];
                i++;
                k++;
            }else{
                result.vetor[k] = outro.vetor[j];
                j++;
                k++;
            }
        }
        while(i < this.size()) result.vetor[k++] = this.vetor[i++];
        while(j < outro.size()) result.vetor[k++] = outro.vetor[j++];
        return result;
    }


}
