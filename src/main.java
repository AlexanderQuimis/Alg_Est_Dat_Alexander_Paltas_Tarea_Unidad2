public class main {
    public static void main(String[] args) {

        Interfaz servicio = new Implementacion();
        Menu menu = new Menu(servicio);
        menu.iniciar();
    }
}
