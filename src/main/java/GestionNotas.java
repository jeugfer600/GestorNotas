public class GestionNotas {
    // BUG 1: Array muy pequeño para pruebas reales (límite fijo)
    private static Alumno[] clase = new Alumno[3];
    private static int contador = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Datos de prueba iniciales
        clase[contador++] = new Alumno("Ana", 8.5);
        clase[contador++] = new Alumno("Luis", 4.0);

        while (true) {
            System.out.println("\n--- GESTOR DE NOTAS v1.0 ---");
            System.out.println("1. Ver lista de alumnos");
            System.out.println("2. Añadir nuevo alumno");
            System.out.println("3. Buscar alumno por nombre");
            System.out.println("4. Calcular media de la clase");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    listarAlumnos();
                    break;
                case "2":
                    anadirAlumno();
                    break;
                case "3":
                    buscarAlumno();
                    break;
                case "4":
                    calcularMedia();
                    break;
                case "5":
                    System.out.println("Saliendo...");
                    return;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    private static void listarAlumnos() {
        System.out.println("\n--- LISTADO ---");
        for (int i = 0; i < contador; i++) {
            System.out.println((i+1) + ". " + clase[i].nombre + " - Nota: " + clase[i].nota);
        }
    }

    private static void anadirAlumno() {
        System.out.print("Nombre del alumno: ");
        String nombre = scanner.nextLine();

        System.out.print("Nota final: ");
        // BUG 2: No se valida si la nota es negativa o mayor que 10
        double nota = Double.parseDouble(scanner.nextLine());

        // BUG 3: No comprobamos si el array 'clase' está lleno antes de asignar
        clase[contador] = new Alumno(nombre, nota);
        contador++;
        System.out.println("Alumno registrado correctamente.");
    }

    private static void buscarAlumno() {
        System.out.print("Introduce el nombre a buscar: ");
        String busqueda = scanner.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < contador; i++) {
            // BUG 4: Error clásico de Java. Comparar Strings con '==' en lugar de .equals()
            if (clase[i].nombre == busqueda) {
                System.out.println("¡Encontrado! La nota de " + clase[i].nombre + " es " + clase[i].nota);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No se ha encontrado al alumno (Revisar lógica de búsqueda).");
        }
    }

    private static void calcularMedia() {
        double suma = 0;
        // Lógica correcta, pero dependiente de que haya alumnos
        if (contador == 0) {
            System.out.println("No hay alumnos para calcular la media.");
            return;
        }
        for (int i = 0; i < contador; i++) {
            suma += clase[i].nota;
        }
        System.out.println("Nota media de la clase: " + (suma / contador));
    }
}