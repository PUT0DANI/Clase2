import java.util.ArrayList;

public class Empresa {
    private final ArrayList<Empleado> empleados;


    //  CONSTRUCTORES
    // constructor por defecto que inicializa el array
    public Empresa() {
        this.empleados = new ArrayList<>();
    }

    public Empresa(ArrayList<Empleado> empleados) {
        this.empleados = empleados;
    }

    //  METODOS

    public void mostrarEmpleados(){
        for (Empleado e : empleados){
            System.out.println(e + ", ");
        }
    }

    public double salarioPromedio(){
        double suma = 0;
        for (Empleado e : empleados){
            suma += e.salario;
        }
        return suma / empleados.size();
    }

    public Empleado mayorAntiguedad(){
        Empleado mayor = empleados.getFirst();
        for (Empleado e : empleados){
            // No uso  antiguedad() porque solo saco los años y de esta forma es mas preciso.
            if (e.getFecha_con().isBefore(mayor.getFecha_con())) {
                mayor = e;
            }
        }
        return mayor;
    }

    public void buscarEmpleado(String buscar){
        boolean encontrado = false;
        for (Empleado e : empleados){
            if ( e.getNombre().equalsIgnoreCase(buscar) || e.getPuesto().equalsIgnoreCase(buscar)){
                encontrado = true;
                System.out.println(e);
            }
        }
        if (!encontrado){
            System.out.println("No esta.");
        }
    }
    //  GETTER AND SETTER

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }
}
