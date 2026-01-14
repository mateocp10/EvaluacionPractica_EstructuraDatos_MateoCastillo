public class Main {
    public static void main(String[] args) {
        
        System.out.println("Prueba del sistema de gestion de envios\n");
        
        // Prueba RouteManager (lista doblemente enlazada)
        RouteManager<Package<String>> ruta = new RouteManager<>();
        
        ruta.add(new Package<>("P001", "Laptop", PackageType.FRAGILE, 8));
        ruta.add(new Package<>("P002", "Ropa", PackageType.STANDARD, 4));
        ruta.add(new Package<>("P003", "Contrato urgente", PackageType.EXPRESS, 1));
        
        System.out.println("Paquete actual: " + ruta.getCurrent());
        
        ruta.moveNext();
        System.out.println("Siguiente: " + ruta.getCurrent());
        
        ruta.movePrev();
        System.out.println("Anterior: " + ruta.getCurrent());
        
        // Prueba eliminacion
        Package<String> paqueteEliminar = new Package<>("P002", null, PackageType.STANDARD, 0);
        boolean eliminado = ruta.remove(paqueteEliminar);
        System.out.println("¿Se elimino P002? " + eliminado);
        System.out.println("Actual después de eliminar: " + ruta.getCurrent());
        
        
        // Prueba HashTable (inventario)
        HashTable<String, Package<String>> inventario = new HashTable<>(8);
        
        Package<String> envio1 = new Package<>("ENV001", "Monitor", PackageType.FRAGILE, 7);
        inventario.put("ENV001", envio1);
        
        System.out.println("\nBusqueda en inventario:");
        System.out.println("ENV001: " + inventario.get("ENV001"));
        System.out.println("ENV999 (no existe): " + inventario.get("ENV999"));
        
        
        // Prueba PrioritySorter
        Package<String>[] listaPaquetes = new Package[] {
            new Package<>("A01", "Medicinas", PackageType.EXPRESS, 2),
            new Package<>("B02", "Vidrio", PackageType.FRAGILE, 10),
            new Package<>("C03", "Libros", PackageType.STANDARD, 5),
            new Package<>("D04", "Documentos", PackageType.EXPRESS, 1)
        };
        
        System.out.println("\nAntes de ordenar:");
        for (Package p : listaPaquetes) {
            System.out.println(p);
        }
        
        PrioritySorter.insertionSort(listaPaquetes);
        
        System.out.println("\nDespues de insertion sort:");
        for (Package p : listaPaquetes) {
            System.out.println(p);
        }
        
        System.out.println("\nPrueba finalizada.");
    }
}