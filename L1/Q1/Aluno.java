public class Aluno {

    

    public int matricula;
    public String nome;
    public float n1_prova;
    public float n2_prova;
    public float n1_trab;


    public float media(float n1, float n2, float t){
        float provas = (n1*2.5f) + (n2*2.5f);
        float trabalho = (t * 2.5f);
        float media_f = (provas + trabalho)/7.5f;

        return media_f;
    }

    public float finalNecessaria(float media_f){
        if(media_f<5 || media_f>7) return 0;
            else{
                float precisa = 10 - media_f;
                return precisa;
            }
    }
    
}
