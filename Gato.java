public class Gato extends Animal{
    private boolean ehDomestico;

    public Gato(String nome, int idade, boolean domestico) {
    super(nome,idade,"Gato");
    this.ehDomestico = domestico;
    }

    @Override
    public void emitirSom() {
        System.out.println("O gato está miando!");
    }

    public boolean isEhDomestico() { return ehDomestico; } 
    public void setEhDomestico( boolean ehDomestico ) {this.ehDomestico = ehDomestico;}   
}
