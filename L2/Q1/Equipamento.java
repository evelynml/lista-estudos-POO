public class Equipamento {

    private int[] valor;

    public Equipamento(int numeroEquipamentos){
        int[] valor = new int[numeroEquipamentos];
        this.valor = valor;
    }


    public int getNumeroEquipamentos(){
        return this.valor.length;
    }

    public int getValor(int num){
        return this.valor[num];
    }

    public void setValor(int num, int valor){
        this.valor[num] = valor;
    }

}
