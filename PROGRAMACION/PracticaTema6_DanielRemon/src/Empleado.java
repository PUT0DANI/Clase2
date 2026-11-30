import java.time.LocalDate;
import java.time.Period;

public class Empleado {
    String nombre;
    String apellidos;
    LocalDate fecha_con;
    String DNI;
    double salario;
    String puesto;

    //  CONSTRUCTORES

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public Empleado(String nombre, LocalDate fecha_con) {
        this.nombre = nombre;
        this.fecha_con = fecha_con;
    }

    public Empleado(String nombre, String apellidos, LocalDate fecha_con, String DNI, double salario, String puesto) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fecha_con = fecha_con;
        this.DNI = DNI;
        this.salario = salario;
        this.puesto = puesto;
    }

    //  METODOS

    public String trabajar(){
        return "Esroy trabajando como " + puesto;
    }

    public int antiguedad(){
        return Period.between(fecha_con, LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return  "Nombre: " + nombre +
                ", apellidos: " + apellidos +
                ", fecha_con: " + fecha_con +
                ", DNI: " + DNI +
                ", salario: " + salario +
                ", puesto='" + puesto;
    }

    //  GETTER AND SETTER


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDate getFecha_con() {
        return fecha_con;
    }

    public void setFecha_con(LocalDate fecha_con) {
        this.fecha_con = fecha_con;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
}
