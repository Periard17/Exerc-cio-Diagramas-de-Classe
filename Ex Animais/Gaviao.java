public class Gaviao extends Ave {
    public Gaviao() {
        super(new VooCurto());
    }
    @Override
    public void emitirSom() {
        System.out.println("Gaviao emitindo som!");
    }
}