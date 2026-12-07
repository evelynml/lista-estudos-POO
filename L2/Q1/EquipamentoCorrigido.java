public class EquipamentoCorrigido extends Equipamento{
    
    private int[] mes;
    private int mesCorrente;

    public EquipamentoCorrigido(int numeroEquipamentos){
        super(numeroEquipamentos);
        this.mes = new int[numeroEquipamentos];
        this.mesCorrente = 1;
    }

    public EquipamentoCorrigido(int numeroEquipamentos, int mesCorrente) {
        super(numeroEquipamentos);
        this.mes = new int[numeroEquipamentos];
        this.mesCorrente = mesCorrente;
    }

    public int getMesCompra(int num){ return this.mes[num];}
    public void setMesCompra(int num, int mes){ this.mes[num] = mes;}

    public void corrige(int percent){
        for(int i=0;i<getNumeroEquipamentos();i++){
            if(this.mes[i] == mesCorrente){
                int valorCorrigido =  getValor(i) + (getValor(i) * percent) / 100;
                setValor(i, valorCorrigido);               
            }
        }avancaMesCorrente();
    }


    private void avancaMesCorrente(){
        if(this.mesCorrente == 12) this.mesCorrente = 1;
        else this.mesCorrente++;
    }

    public void substitui(EquipamentoCorrigido outro){
        if(this.getNumeroEquipamentos() == outro.getNumeroEquipamentos()){
            for(int i=0;i<this.getNumeroEquipamentos();i++){
                this.setValor(i, outro.getValor(i));
                this.setMesCompra(i, outro.getMesCompra(i));
            }
        }
    }

}
