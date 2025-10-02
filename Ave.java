public class Ave extends Animal {


    boolean corral, vuela, ornamental; 
    String color_plumaje;

    public Ave(String doc_propietario, int edad, Genero genero, String nombre, float peso) {
        super(doc_propietario, edad, genero, nombre, peso);
    }

    public Ave(String color_plumaje, boolean corral, boolean ornamental, boolean vuela, String doc_propietario, int edad, Genero genero, String nombre, float peso) {
        super(doc_propietario, edad, genero, nombre, peso);
        this.color_plumaje = color_plumaje;
        this.corral = corral;
        this.ornamental = ornamental;
        this.vuela = vuela;
    }

    
    
}
