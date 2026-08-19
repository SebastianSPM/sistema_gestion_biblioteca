public class Main{
    public static void main(String args[]){

        SistemaBiblioteca biblioteca = new SistemaBiblioteca();

        Material libro1 = new Libro(
                "1",
                "100 años de soledad",
                1990,
                true,
                "Gabriel García Márquez",
                "978-3-1614"
        );

        Material libro2 = new Libro(
                "2",
                "El principito",
                1943,
                true,
                "Antoine de Saint-Exupéry",
                "978-3-1615"
        );

        Material revista1 = new Revista(
                "1138-1426",
                "Los mejores vestidos del momento",
                2025,
                true,
                6,
                "Vestidos"
        );

        Material revista2 = new Revista(
                "1138-1427",
                "Tendencias de moda 2026",
                2026,
                true,
                7,
                "Moda"
        );

        biblioteca.registrarMaterial(libro1);
        biblioteca.registrarMaterial(libro2);
        biblioteca.registrarMaterial(revista1);
        biblioteca.registrarMaterial(revista2);

        System.out.println("\n*** MOSTRANDO CATALOGO ***\n");

        biblioteca.mostrarCatalogo();

        System.out.println("\n*** BUSCANDO MATERIAL EN BIBLIOTECA ***\n");

        Material material = biblioteca.buscarMaterial("1");

        if (material != null) {
            material.mostrarInfo();
        }

        Material materialInexistente = biblioteca.buscarMaterial("999");

        if (materialInexistente == null) {
            System.out.println("El material no existe.");
        }

        System.out.println("\n*** LISTA DE ESPERA ***\n");

        biblioteca.agregarEspera("1", "Juan");
        biblioteca.agregarEspera("1", "Pedro");
        biblioteca.agregarEspera("1", "Ana");
        System.out.println("Siguiente: " + biblioteca.siguienteEnEspera("1"));
        System.out.println("Siguiente: " + biblioteca.siguienteEnEspera("1"));

        System.out.println("\n*** MEMBRESÍAS ***\n");

        System.out.println("Registrar Juan: " + biblioteca.registrarMiembro("Juan"));
        System.out.println("Registrar Pedro: " + biblioteca.registrarMiembro("Pedro"));
        System.out.println("Registrar Ana: " + biblioteca.registrarMiembro("Ana"));
        System.out.println("Registrar Juan nuevamente: " + biblioteca.registrarMiembro("Juan"));
        System.out.println("¿Juan tiene membresía? " + biblioteca.tieneMembresia("Juan"));
        System.out.println("¿Carlos tiene membresía? " + biblioteca.tieneMembresia("Carlos"));
    }
}