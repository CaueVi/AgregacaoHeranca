public class Main {
    public static void main(String[] args){

        EmpresaLogistica empresaLogistica = new EmpresaLogistica();

        empresaLogistica.frota.add(new Caminhao(10000, "ABC-1234", 4));
        empresaLogistica.frota.add(new Caminhao(15000, "DEF-5678", 6));

        empresaLogistica.frota.add(new Van(2000, "GHI-9012", true));
        empresaLogistica.frota.add(new Van(2500, "JKL-3456", false));

        //Gerar relatório para 500KM
        empresaLogistica.gerarRelatorioCustos(500);
    }
}
