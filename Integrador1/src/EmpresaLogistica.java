import java.util.ArrayList;

public class EmpresaLogistica{
    ArrayList<Veiculo> frota = new ArrayList<>();

    public void gerarRelatorioCustos(double distancia){
        System.out.println("=== Relatório de custos ===");
        for (Veiculo veiculo : frota){
            veiculo.calcularCustoViagem(distancia);
        }
        System.out.println("---------------------");
    }
}
