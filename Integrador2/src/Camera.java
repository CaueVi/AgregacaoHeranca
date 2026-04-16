public class Camera extends DispositivoSeguranca implements DispositivoConectado{
    private String resolucao;

    public Camera(String localizacao, boolean ativo, String resolucao) {
        super(ativo, localizacao);
        this.resolucao = resolucao;
    }

    @Override
    public void dispararAlerta(){
        System.out.println("Gravando imagens em alta resolução em " + this.localizacao +
                " e ennviado para central");
    }

    @Override
    public void conectarWiTone(){
        System.out.println("Camêra conectada via protocolo seguro SSl");
    }

    @Override
    public void realizarAutodiagnostico(){
        System.out.println("Camêra em " + this.localizacao + " passou no autodiagnóstico@");
    }
}
