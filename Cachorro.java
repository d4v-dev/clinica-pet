public class Cachorro extends Animal{
    private String raca; 

    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade, "Cachorro");
        this.raca = raca;
    }

    @Override
    public void emitirSom() {
        System.out.println("O cachorro está latindo!");
    }
    public String getRaca() { return raca;}
    public void setRaca(String raca) { this.raca = raca;}
}