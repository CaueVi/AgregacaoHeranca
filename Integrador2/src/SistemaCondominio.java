public class SistemaCondominio {
    public static void main(String[] args){
        Condominio condominio = new Condominio("Residencial Franca");

        Camera cam1 = new Camera("Entrada", true, "4K");
        Camera cam2 = new Camera("Garagem", true, "1080p");

        SensorMovimento s1 = new SensorMovimento("Corredor", true, 0.8);
        SensorMovimento s2 = new SensorMovimento("Portão", false, 0.9);

        condominio.adicionarDispositivo(cam1);
        condominio.adicionarDispositivo(cam2);
        condominio.adicionarDispositivo(s1);
        condominio.adicionarDispositivo(s2);

        condominio.testeGeralSeguranca();
    }
}
