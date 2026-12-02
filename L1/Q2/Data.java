public class Data {
    
    private int dia;
    private int mes;
    private int ano;

    public Data(int d, int m, int a){
        if(validarData(d, m, a)){
            this.dia = d;
            this.mes = m;
            this.ano = a;
        }else{
            this.dia = 1;
            this.mes = 1;
            this.ano = 0001;
        }
    }

    public int compara(Data outra){
        if(this.ano>outra.getAno()) return 1;
        if(this.ano<outra.getAno()) return -1;
        if(this.mes>outra.getMes()) return 1;
        if(this.mes<outra.getMes()) return -1;
        if(this.dia>outra.getDia()) return 1;
        if(this.dia<outra.getDia()) return -1;
        
        return 0;
    }
    

    public boolean isBissexto(int ano){       
        if(ano%100==0 && !(ano%400==0)) return false;
        else if(ano%4 == 0) return true;
        return false;
    }


    private boolean validarData(int d, int m, int a){
        if(a<1||m<1||m>12||d<1||d>31) return false;

            else if(isBissexto(a)){
                if(m==4 || m==6 || m==9 || m==11){
                    if(d>30) return false;
                        }else if(m==2){
                            if(d>29) return false;
                        }        
            }
            else{
                if(m==4 || m==6 || m==9 || m==11){
                    if(d>30) return false;
                        }else if(m==2){
                            if(d>28) return false;
                        }
            }
        return true;
    }
    
  
    public String getMesExtenso(){
        String[] meses = {
            "Janeiro", "Fevereiro", "Marco", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
        };
        return meses[mes-1];
    }
    
    
    public int getAno(){
        return this.ano;
    }

    public int getDia(){
        return this.dia;
    }

    public int getMes(){
        return this.mes;
    }

    @Override
    public Data clone() {
        return new Data(this.dia, this.mes, this.ano);
    }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + ano;
    }

}

