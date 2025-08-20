public class Carro extends Veiculo{

    public Carro(String marca, String cor, String Modelo){
        super(marca,cor,Modelo);
    }

    @Override
    public void iniciarVeiculo() {
        System.out.println("Carro está iniciado...");
    }
}
