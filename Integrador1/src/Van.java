public class Van extends Veiculo{
    private boolean refrigerada;

    public Van() {
        super();
    }

    public Van(double capacidadeCarga, String placa, boolean refrigerada) {
        super(capacidadeCarga, placa);
        this.refrigerada = refrigerada;
    }

    @Override
    public double calcularCustoViagem(double distancia){
        double custo = distancia * 3.00;
        if (this.refrigerada == true){
            custo += 100;
        }
        System.out.println("Custo de viagem: " + custo);
        return custo;
    }
}
