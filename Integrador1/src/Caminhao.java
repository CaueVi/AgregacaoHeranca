public class Caminhao extends Veiculo{
    private int quantidadeEixos;

    public Caminhao() {
        super();
    }

    public Caminhao(double capacidadeCarga, String placa, int quantidadeEixos) {
        super(capacidadeCarga, placa);
        this.quantidadeEixos = quantidadeEixos;
    }

    @Override
    public double calcularCustoViagem(double distancia){
        double custo = (distancia * 5.00) + (this.quantidadeEixos * 50.00);
        System.out.println("Custo da viagem: " + custo);
        return custo;
    }
}
