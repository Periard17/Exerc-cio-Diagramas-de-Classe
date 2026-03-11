public abstract class Ave implements Animal {
    protected Voador comportamentoVoo;
    
    public Ave(Voador comportamentoVoo) {
        this.comportamentoVoo = comportamentoVoo;
    
    }

    public void performarVoo() {
        if (comportamentoVoo != null) {
            comportamentoVoo.voar();
        } else {
            System.out.println("Este ave não voa"); 
        }
    }

    public void setComportamentoVoo(Voador comportamentoVoo) {
        this.comportamentoVoo = comportamentoVoo;
    }
}