public class VooFumantes extends Voo{

        private final int cadeirasF;

        public VooFumantes(int numero, Data data, int maxVagas, int cadeirasF){
            super(numero,data);
            this.ocupadas = new boolean[maxVagas];
            this.cadeirasF = cadeirasF;
        }

        public int maxVagas(){
            return this.ocupadas.length;
        }

        public int cadeirasFumantes(){
            return this.cadeirasF;
        }

        public char  tipo(int cadeira){
            if(cadeira>(maxVagas()-this.cadeirasF) && (cadeira<maxVagas())) return 'F';
            return 'N';
        }


}
