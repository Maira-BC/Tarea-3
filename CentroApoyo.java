import java.util.*;

public class CentroApoyo {

    // clase que representa a un estudiante
    static class Estudiante {
        String nombre;
        String curso;
        double nota;

        // constructor: crea un nuevo estudiante con el nombre, curso y nota especificados
        public Estudiante(String nombre, String curso, double nota) {
            this.nombre = nombre;
            this.curso = curso;
            this.nota = nota;
        }

        // getters: necesarios para usar stream
        public String getNombre() {
            return nombre;
        }
        public String getCurso() {
            return curso;
        }
        public double getNota() {
            return nota;
        }

    }

    // método para verificar si un estudiante pertenece a un curso
    static boolean perteneceACurso(List<Estudiante> estudiantes, String nombreEstudiante, String curso) {
        return estudiantes.stream()
                .anyMatch(e -> e.getNombre().equalsIgnoreCase(nombreEstudiante) && e.getCurso().equalsIgnoreCase(curso));
    }

    // método para verificar si un estudiante está aprobado
    static boolean estaAprobado(List<Estudiante> estudiantes, String nombreEstudiante) {
        return estudiantes.stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombreEstudiante))
                .anyMatch(e -> e.getNota() >= 4.0);
    }

    // método para verificar si un estudiante está reprobado
    static boolean estaReprobado(List<Estudiante> estudiantes, String nombreEstudiante) {
        return estudiantes.stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombreEstudiante))
                .anyMatch(e -> e.getNota() < 4.0);
    }

    // método para verificar pertenencia a un curso y estado académico del estudiante
    static void verificarPertenencia(List<Estudiante> estudiantes, Scanner scanner) {
        System.out.print("Ingrese nombre del estudiante: ");
        String nombreEstudiante = scanner.nextLine();
        System.out.print("Ingrese curso: ");
        String curso = scanner.nextLine();

        if (perteneceACurso(estudiantes, nombreEstudiante, curso)) {
            System.out.println("El estudiante pertenece al curso.");
            if (estaAprobado(estudiantes, nombreEstudiante)) {
                System.out.println("El estudiante está aprobado.");
            }
            else if (estaReprobado(estudiantes, nombreEstudiante)) {
                System.out.println("El estudiante está reprobado.");
            }
            else {
                System.out.println("El estado del estudiante no está definido.");
            }
        }
        else {
            System.out.println("El estudiante no pertenece al curso.");
        }
    }

    // método para mostrar estado del estudiante
    static void mostrarEstadoEstudiante(List<Estudiante> estudiantes, Scanner scanner) {
        System.out.print("Ingrese nombre del estudiante: ");
        String nombreEstudiante = scanner.nextLine();

        estudiantes.stream()
            .filter(e -> e.getNombre().equalsIgnoreCase(nombreEstudiante))
            .findFirst()
            .ifPresentOrElse(
                e -> {
                    System.out.println("Nota: " + e.getNota());
                    if (estaAprobado(estudiantes, nombreEstudiante)) {
                        System.out.println("Estado: Aprobado");
                    }
                    else if (estaReprobado(estudiantes, nombreEstudiante)) {
                        System.out.println("Estado: Reprobado");
                    }
                    else {
                        System.out.println("Estado: No definido");
                    }
                },
                () -> System.out.println("El estudiante no se encuentra en la lista de estudiantes.")
            );
    }

    // método para calculadora
    static void calculadora(Scanner scanner) {
        System.out.print("Ingrese primer número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Ingrese segundo número: ");
        double num2 = scanner.nextDouble();

        scanner.nextLine(); // limpiar buffer

        System.out.print("Operación (+,-,*,/): ");
        String operacion = scanner.nextLine();

        double resultado = 0;

        switch (operacion) {
            case "+":
                resultado = num1 + num2;
                break;
            case "-":
                resultado = num1 - num2;
                break;
            case "*":
                resultado = num1 * num2;
                break;
            case "/":
                if (num2 != 0) {
                    resultado = num1 / num2;
                }
                else {
                    System.out.println("Error: División por cero.");
                    return; // salir del método
                }
                break;
            default:
                System.out.println("Operación no válida.");
                return; // salir del método
        }

        System.out.println("Resultado: " + resultado);
    }

    // método para el menú
    static void menu(List<Estudiante> estudiantes) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nMenú:");
            System.out.println("1. Verificar pertenencia a un curso");
            System.out.println("2. Mostrar estado del estudiante");
            System.out.println("3. Calculadora");
            System.out.println("0. Salir");
            System.out.print("Ingrese una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            if (opcion == 1) {
                verificarPertenencia(estudiantes, scanner);
            }

            else if (opcion == 2) {
                mostrarEstadoEstudiante(estudiantes, scanner);
            }
            else if (opcion == 3) {
                calculadora(scanner);
            }
        }

        while (opcion != 0);
    }

    public static void main(String[] args) {

        // lista de estudiantes (base de reconocimiento)
        var estudiantes = java.util.List.of(
            new Estudiante("pepito", "ptec102", 5.0),
            new Estudiante("juanito", "ptec102", 6.0),
            new Estudiante("francisca", "ptec102", 7.0),
            new Estudiante("javiera", "ptec102", 4.3),
            new Estudiante("pepito", "cinf102", 5.3),
            new Estudiante("juanito", "cinf102", 2.1),
            new Estudiante("francisca", "cinf102", 3.0),
            new Estudiante("javiera", "cinf102", 4.0),
            new Estudiante("jorge", "cinf102", 6.7),
            new Estudiante("jorge", "cfis302", 6.7),
            new Estudiante("estrella", "cfis302", 5.5),
            new Estudiante("alejandro", "cfis302", 4.8),
            new Estudiante("florencio", "cfis302", 2.5),
            new Estudiante("maite", "cfis302", 5.7),
            new Estudiante("maite", "obst004", 6.3),
            new Estudiante("florencio", "obst004", 3.5),
            new Estudiante("magnolia", "obst004", 6.0),
            new Estudiante("blanca", "mate101", 5.9),
            new Estudiante("cristobal", "mate101", 3.5),
            new Estudiante("sebastian", "mate101", 3.7),
            new Estudiante("marcos", "mate101", 4.0),
            new Estudiante("bautista", "ptec202", 6.4),
            new Estudiante("catalina", "lengua201", 5.0),
            new Estudiante("mateo", "lengua201", 4.0),
            new Estudiante("valentina", "ing007", 7.0),
            new Estudiante("ines", "ing007", 6.0),
            new Estudiante("sofia", "ing007", 2.2),
            new Estudiante("catalina", "ing007", 3.0),
            new Estudiante("alexander", "mate202", 5.1),
            new Estudiante("lucas", "mate202", 6.2),
            new Estudiante("magdalena", "cinf202", 7.0),
            new Estudiante("jungkook", "ing007", 2.9),
            new Estudiante("namjoon", "ing007", 7.0),
            new Estudiante("namjoon", "lengua201", 6.9),
            new Estudiante("jimin", "ing007", 2.8),
            new Estudiante("taehyung", "mate202", 5.0),
            new Estudiante("hoseok", "mate202", 4.0),
            new Estudiante("seokjin", "lengua201", 3.0),
            new Estudiante("yoongi", "lengua201", 6.0),
            new Estudiante("taylor", "ing007", 7.0),
            new Estudiante("olivia", "ing007", 6.0)

        );

        menu(estudiantes);
    }
}