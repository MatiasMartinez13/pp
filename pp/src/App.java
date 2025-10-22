public class App {
    public static void main(String[] args) {
        Empresa empresa = new Empresa();
        Empleado[] empleados = {
            new Desarrollador("Ana", 120000, "Java"),
            new Gerente("Luis", 180000, "Ventas"),
            new Desarrollador("Carlos", 150000, "Python")
        };
        System.out.println("=== Información de empleados ===");
        for (Empleado e : empleados) {
            empresa.mostrarInformacion(e);
        }
        empresa.ordenarPorSueldo(empleados);
        System.out.println("\n=== Empleados ordenados por sueldo (descendente) ===");
        for (Empleado e : empleados) {
            System.out.println(e.mostrarDatos());
        }
        System.out.println("\n=== Búsqueda por nombre ===");
        Empleado buscado = empresa.buscarPorNombre(empleados, "Carlos");
        if (buscado != null) {
            System.out.println("Encontrado → " + buscado.mostrarDatos());
        }
    }
}
