public class Prova {
    
    public char[] resposta = new char[15];
    public Gabarito gabarito;
    public int questao_atual;

    public Prova(Gabarito gabarito){
        this.gabarito = gabarito;
        this.questao_atual = 0;
    }

    public void respostaAluno(char resposta){
        if(questao_atual<15){
            this.resposta[questao_atual] = resposta;
            questao_atual++;
        }
    }

    public int acertos(){
        int cont=0;
        for(int i=0;i<15;i++){
            if(resposta[i]==gabarito.respostaQuestao(i+1)){
                cont ++;
            }
        }return cont;
    }

    public float nota(){
        int acertos_p=0;
        int acertos_u=0;

        for(int i=0;i<10;i++){
            if(this.resposta[i]==gabarito.respostaQuestao(i+1)) acertos_p++;
        }
        for(int j=10;j<15;j++){
            if(this.resposta[j]==gabarito.respostaQuestao(j+1)) acertos_u++;
        }

        float nota = (acertos_p*0.5f)+(acertos_u);
        return nota;
    }

    public float maior(Prova p1){
        int ac1 = this.acertos();
        int ac2 = p1.acertos();

        if(ac2>ac1) return ac2;
        if(ac1>ac2) return ac1;
        
            float n1 = this.nota();
            float n2 = p1.nota();

            if(n1>n2 || n2==n1) return n1;
            else return n2;
    }
}
