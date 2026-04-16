import java.util.ArrayList;

public class Condominio {
    private String nome;

    ArrayList<DispositivoSeguranca> dispositivos;

    public Condominio(String nome) {
        this.nome = nome;
        this.dispositivos = new ArrayList<>();
    }

    //Agregação
    public void adicionarDispositivo(DispositivoSeguranca d){
        dispositivos.add(d);
    }

    public void testeGeralSeguranca(){
        System.out.println("=== Teste de segurança do " + nome + " ===");

        for (DispositivoSeguranca d : dispositivos){
            d.statusDispositivo();
            d.dispararAlerta();

            if (d instanceof DispositivoConectado){
                DispositivoConectado dc = (DispositivoConectado) d;
                dc.realizarAutodiagnostico();
            }
            System.out.println("-------------------------");
        }

    }
}
