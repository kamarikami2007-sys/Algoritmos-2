


public class Perro extends Animal {

    public Perro(String doc_propietario, int edad, Genero genero, String nombre, float peso) {
        super(doc_propietario, edad, genero, nombre, peso);
    }

    public Perro(boolean esterilizado, Raza raza, String vacunas, String doc_propietario, int edad, Genero genero, String nombre, float peso) {
        super(doc_propietario, edad, genero, nombre, peso);
        this.esterilizado = esterilizado;
        this.raza = raza;
        this.vacunas = vacunas;
    }



        public static enum Raza {
            LABRADOR,
            YORKIE,
            ROTTWEILER,
            DOBERMAN,
            CRIOLLO
        }

       private  String  vacunas;
       private boolean esterilizado;
       private Raza raza;

    }


