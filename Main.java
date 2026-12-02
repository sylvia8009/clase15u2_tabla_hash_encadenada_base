public class Main {
    public static void main(String[] args) {
        TablaHashEncadenada directorio = new TablaHashEncadenada(5);

        directorio.insertar("A1", "Ana Torres");
        directorio.insertar("B0", "Bruno Diaz");
        directorio.insertar("C1", "Carla Vera");

        directorio.mostrarTabla();
        System.out.println("Buscar A1: " + directorio.buscar("A1"));
        System.out.println("Buscar B0: " + directorio.buscar("B0"));

        System.out.println("\n--- Pruebas de colisiones, actualizacion y eliminacion ---");
        // TODO 5: Pruebas de colisiones, actualizacion y eliminacion
        directorio.insertar("D0", "Diego Ortiz");
        directorio.insertar("E2", "Elena Ruiz");
        directorio.insertar("A1", "Ana Torres Actualizada");
        directorio.eliminar("B0");

        directorio.mostrarTabla();
    }
}
