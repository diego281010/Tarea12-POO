public class Persona {
    private String cedula;
    private String nombreCompleto;
    private int edad;

    public Persona(String cedula, String nombreCompleto, int edad) {
        setCedula(cedula);
        setNombreCompleto(nombreCompleto);
        setEdad(edad);
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void mostrarDatos() {
        System.out.println("Nombre completo: " + getNombreCompleto());
        System.out.println("Cedula: " + getCedula());
        System.out.println("Edad: " + getEdad());
    }
}
