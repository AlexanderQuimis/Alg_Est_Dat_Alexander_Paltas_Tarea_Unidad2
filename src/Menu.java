import java.util.Scanner;

public class Menu {

    private Interfaz tareaService;
    private Scanner sc = new Scanner(System.in);

    public Menu(Interfaz tareaService) {
        this.tareaService = tareaService;
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese la tarea: ");
                    tareaService.agregarTarea(sc.nextLine());
                }
                case 2 -> tareaService.completarTarea();
                case 3 -> tareaService.eliminarTarea();
                case 4 -> tareaService.mostrarTareasPendientes();
                case 5 -> tareaService.mostrarProximaTarea();
                case 6 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 6);
    }

    private void mostrarMenu() {
        System.out.println("\n--- GESTIÓN DE TAREAS ---");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Completar tarea");
        System.out.println("3. Eliminar tarea");
        System.out.println("4. Ver tareas pendientes");
        System.out.println("5. Ver próxima tarea");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }
}