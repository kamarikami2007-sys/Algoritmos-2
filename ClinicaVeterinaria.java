public class ClinicaVeterinaria {

    String razonSocial, NIT, direccion, telefono; 

    Perro[] perros;
    Gato[] gatos;

    public ClinicaVeterinaria() 
    {


    }

    public ClinicaVeterinaria(String NIT, String direccion, String razonSocial, String telefono) {
        this.NIT = NIT;
        this.direccion = direccion;
        this.razonSocial = razonSocial;
        this.telefono = telefono;
        perros = new Perro[50];
        gatos = new Gato[50];
    }
    
    public void registrarIngresoPerro(Perro mascota)
    {

    }
public void registrarSalidaMascota(Perro mascota)
    {
        
    }


    
}
