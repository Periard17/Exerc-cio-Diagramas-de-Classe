public class Main {
    public static void main(String[] args) {
        Ave aguia = new Aguia();
        Ave falcao = new Falcao();
        Ave galinha = new Galinha();
        Ave avestruz = new Avestruz();
        Ave gaviao = new Gaviao();

        aguia.emitirSom();
        aguia.performarVoo();

        falcao.emitirSom();
        falcao.performarVoo();

        galinha.emitirSom();
        galinha.performarVoo();

        avestruz.emitirSom();
        avestruz.performarVoo();

        gaviao.emitirSom();
        gaviao.performarVoo();
    }
 }