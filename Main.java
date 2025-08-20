public class Main {

    public static void main(String[] args) {

        Carro carro = new Carro("Hyundai", "Preto", "HB20");

       Veiculo v1 = new Veiculo("", "", "");

       Veiculo v2 = v1;
       v2.iniciarVeiculo();
        
       carro.iniciarVeiculo();

       System.out.println("   ");
       System.out.println("");

    }
}
