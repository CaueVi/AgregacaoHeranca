public abstract class Veiculo{
    protected String placa;
    protected double capacidadeCarga;

    public Veiculo() {
    }

    public Veiculo(double capacidadeCarga, String placa) {
        this.capacidadeCarga = capacidadeCarga;
        this.placa = placa;
    }

    public void exibirDados(){
        System.out.println(" === Dados do veículo === ");
        System.out.println("Placa: " + this.placa);
        System.out.println("Capacidade de carga: " + this.capacidadeCarga);
    }

    public abstract double calcularCustoViagem(double distancia);
}