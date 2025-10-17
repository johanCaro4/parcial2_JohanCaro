
package logicaNegocioJohan;

/**
 *
 * @author JohanCaro
 */
public class Persona_Johan_1096539508 {
    
    private String nombre;
    private String apellido;
    private int cedula;
    private int edad;
    private String genero;
    private String correo;

    public Persona_Johan_1096539508 (String nombre, String apellido, int cedula, int edad, String genero, String correo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.edad = edad;
        this.genero = genero;
        this.correo = correo;
    }
   
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getCedula() { return cedula; }
    public void setNacionalidad(String nacionalidad) { this.cedula = cedula; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    // Método para mostrar la información completa
    public String mostrarInformacion() {
        return "Nombre: " + nombre + " " + apellido + "\n" +
               "Edad: " + edad + "\n" +
               "Género: " + genero + "\n" +
               "Cedula: " + cedula + "\n" +
               "Correo: " + correo;
    }
        public static void main(String[] args) {
       
    }
}







