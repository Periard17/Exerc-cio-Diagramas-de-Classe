public class Aguia extends Ave {
    public Aguia() {
        super(new VooLongo());
    }
    @Override
    public void emitirSom() {
        System.out.println("Águia emitindo som!");
    }
}    

