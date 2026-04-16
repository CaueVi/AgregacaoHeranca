public class SensorMovimento extends DispositivoSeguranca implements DispositivoConectado{
    private double sensibilidade;

    public SensorMovimento(String localizacao, boolean ativo, double sensibilidade) {
        super(ativo, localizacao);
        this.sensibilidade = sensibilidade;
    }

    @Override
    public void dispararAlerta(){
        System.out.println("Movimento detectado em " + this.localizacao +
                ". Acionando luzes de emergência.");
    }

    @Override
    public void conectarWiTone(){
        System.out.println("Sensor conectado via rádio frequência de 433 Mhz");
    }

    @Override
    public void realizarAutodiagnostico(){
        System.out.println("Sensor em " + this.localizacao);
    }
}
