public class GestoreGioco {
    private int numeroVincente;


    public GestoreGioco() {
        numeroVincente = 19;
    }

    int numeroVincitori = 0; 
    public void verifica(int num) {
        if (num == numeroVincente) {
            //verifica num
            numeroVincitori = numeroVincitori + 1;
            System.out.println("complimenti hai vinto!");
            System.out.println("il numero di vincitori è " + numeroVincitori + "!");
         }     
        }
    }

