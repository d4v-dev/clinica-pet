public class Consulta {
    private String data; 
    private String hora;
    private Veterinario veterinario;
    private Animal animal;
    private String diagnostico;

    public Consulta(String data, String hora, Veterinario veterinario, Animal animal, String diagnostico) {
        this.data = data;
        this.hora = hora;
        this.veterinario = veterinario;
        this.animal = animal;
        this.diagnostico = diagnostico;
    }

    public String getData() { return data;}
    public void setData(String data) { this.data = data;}

    public String getHora() {return hora;}
    public void setHora( String hora ) { this.hora = data;}

    public Veterinario getVeterinario() { return veterinario;}
    public void setVeterinario( Veterinario veterinario) {this.veterinario = veterinario;}

    public Animal getAnimal() { return animal;}
    public void setAnimal( Animal animal) {this.animal = animal;}

    public String getDiagnostico() { return diagnostico;}
    public void setDiagnostico( String diagnostico ) {this.diagnostico = diagnostico;}
}

