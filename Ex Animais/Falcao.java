public class Falcao extends Ave {
    public Falcao() {
        super(new VooCurto());
    }
    @Override
    public void emitirSom() {
        System.out.println("Falcão emitindo som!");
    }

}