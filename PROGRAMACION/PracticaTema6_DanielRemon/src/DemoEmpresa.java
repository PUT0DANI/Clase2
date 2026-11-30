import java.time.LocalDate;
import java.util.Scanner;

public class DemoEmpresa {
    static void main() {
        //  Crear empleados
        Empleado e1 = new Empleado("Manolo", "Diaz", LocalDate.of(2006,5,5), "18677612D", 1300.50, "Limpiador");
        Empleado e2 = new Empleado("Mariano", "Perez", LocalDate.of(2010,8,23), "18674124D", 1920.30, "GerenteA");
        Empleado e3 = new Empleado("Pacoo", "Sanchez", LocalDate.of(2015,1,8), "18889892S", 2600.10, "Director");

        // Crear empresa
        Empresa empresa1 = new Empresa();

        // Añadir empleados a la empresa
        empresa1.getEmpleados().add(e1);
        empresa1.getEmpleados().add(e2);
        empresa1.getEmpleados().add(e3);

        //  Mostrar Empleados
        empresa1.mostrarEmpleados();
        // SalarioPromedio
        System.out.print("El promedio del sueldo es: ");
        System.out.println(empresa1.salarioPromedio());
        // Empleado mayor antiguedad
        System.out.print("El empleado mas antiguo es: ");
        System.out.println(empresa1.mayorAntiguedad());

        // Buscar empleado
        Scanner sc = new Scanner(System.in);
        System.out.print("Dime el nombre o el puesto de un empleado: ");
        String buscar = sc.nextLine();
        empresa1.buscarEmpleado(buscar);


    }
}
