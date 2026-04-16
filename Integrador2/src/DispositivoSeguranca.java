public abstract class DispositivoSeguranca {
    protected String localizacao;
    protected boolean ativo;

    public DispositivoSeguranca(boolean ativo, String localizacao) {
        this.ativo = ativo;
        this.localizacao = localizacao;
    }

    public void statusDispositivo(){
        System.out.println("=== STATUS ===");
        System.out.println("Dispositivo em: " + this.localizacao + "\n" +
                (this.ativo ? "Está ativo" : "Está inativo"));
    }

    public abstract void dispararAlerta();

}
