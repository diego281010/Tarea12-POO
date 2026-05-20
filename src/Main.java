import java.util.ArrayList;
import java.util.Scanner;


public class Main{

    Scanner sc = new Scanner(System.in);
    ArrayList<Persona> personas = new ArrayList<>();

    void main() {

        int opcion = 0;

        do {
            try {

                System.out.println("\n===== MENU =====");
                System.out.println("1. Registrar persona");
                System.out.println("2. Mostrar registros");
                System.out.println("3. Actualizar registro");
                System.out.println("4. Eliminar registro");
                System.out.println("5. Buscar por cedula");
                System.out.println("6. Mostrar cantidad por tipo");
                System.out.println("7. Salir");
                System.out.print("Seleccione una opcion: ");

                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {

                    case 1:
                        registrarPersona();
                        break;
                    case 2:
                        mostrarRegistros();
                        break;
                    case 3:
                        actualizarRegistro();
                        break;
                    case 4:
                        eliminarRegistro();
                        break;
                    case 5:
                        buscarPorCedula();
                        break;
                    case 6:
                        contarTipos();
                        break;
                    case 7:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Error: opcion invalida.");

                }

            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar solo numeros.");
            }

        } while (opcion != 7);
    }

    public void registrarPersona() {
        try {

            System.out.println("\n1. Estudiante");
            System.out.println("2. Docente");
            System.out.print("Seleccione tipo: ");

            int tipo = Integer.parseInt(sc.nextLine());

            System.out.print("Ingrese cedula: ");
            String cedula = sc.nextLine();

            if (cedula.isEmpty()) {
                System.out.println("Campo obligatorio.");
                return;
            }

            // Evitar cedulas repetidas
            for (Persona p : personas) {
                if (p.getCedula().equals(cedula)) {
                    System.out.println("Ya existe una persona con esa cedula.");
                    return;
                }
            }

            System.out.print("Ingrese nombre: ");
            String nombre = sc.nextLine();

            if (nombre.isEmpty()) {
                System.out.println("Campo obligatorio.");
                return;
            }

            System.out.print("Ingrese edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            if (tipo == 1) {

                System.out.print("Ingrese carrera: ");
                String carrera = sc.nextLine();

                if (carrera.isEmpty()) {
                    System.out.println("Campo obligatorio.");
                    return;
                }

                Estudiante est = new Estudiante(cedula, nombre, edad, carrera);
                personas.add(est);

            } else if (tipo == 2) {

                System.out.print("Ingrese asignatura: ");
                String asignatura = sc.nextLine();

                if (asignatura.isEmpty()) {
                    System.out.println("Campo obligatorio.");
                    return;
                }

                Docente doc = new Docente(cedula, nombre, edad, asignatura);
                personas.add(doc);

            } else {
                System.out.println("Tipo invalido.");
                return;
            }

            System.out.println("Registro agregado correctamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar solo numeros.");
        }

    }

    public void mostrarRegistros() {

        if (personas.isEmpty()) {
            System.out.println("No existen registros.");
            return;
        }

        for (int i = 0; i < personas.size(); i++) {

            System.out.println("\nIndice: " + i);
            personas.get(i).mostrarDatos();
        }
    }

    public void actualizarRegistro() {

        try {

            mostrarRegistros();

            System.out.print("\nIngrese indice a actualizar: ");
            int indice = Integer.parseInt(sc.nextLine());

            if (indice < 0 || indice >= personas.size()) {
                System.out.println("Registro no encontrado.");
                return;
            }

            Persona p = personas.get(indice);

            System.out.print("Nuevo nombre: ");
            p.setNombreCompleto(sc.nextLine());

            System.out.print("Nueva edad: ");
            p.setEdad(Integer.parseInt(sc.nextLine()));

            if (p instanceof Estudiante) {

                System.out.print("Nueva carrera: ");
                ((Estudiante) p).setCarrera(sc.nextLine());

            } else if (p instanceof Docente) {

                System.out.print("Nueva asignatura: ");
                ((Docente) p).setAsignatura(sc.nextLine());
            }

            System.out.println("Registro actualizado.");

        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar solo numeros.");
        }

    }

    public void eliminarRegistro() {

        try {

            mostrarRegistros();

            System.out.print("\nIngrese indice a eliminar: ");
            int indice = Integer.parseInt(sc.nextLine());

            if (indice < 0 || indice >= personas.size()) {
                System.out.println("Registro no encontrado.");
                return;
            }

            System.out.print("Seguro que desea eliminar? (s/n): ");
            String confirmacion = sc.nextLine();

            if (confirmacion.equalsIgnoreCase("s")) {
                personas.remove(indice);
                System.out.println("Registro eliminado.");
            } else {
                System.out.println("Operacion cancelada.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar solo numeros.");
        }

    }

    public void buscarPorCedula() {

        System.out.print("Ingrese cedula: ");
        String cedula = sc.nextLine();

        for (Persona p : personas) {

            if (p.getCedula().equals(cedula)) {
                p.mostrarDatos();
                return;
            }
        }

        System.out.println("Persona no encontrada.");
    }

    public void contarTipos() {

        int estudiantes = 0;
        int docentes = 0;

        for (Persona p : personas) {

            if (p instanceof Estudiante) {
                estudiantes++;
            } else if (p instanceof Docente) {
                docentes++;
            }
        }

        System.out.println("Cantidad de estudiantes: " + estudiantes);
        System.out.println("Cantidad de docentes: " + docentes);
    }
}
