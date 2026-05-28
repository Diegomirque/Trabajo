  public class app {

    public static void main(String[] args){

       Empleado empleado1 = new Empleado("Juan",2500);

        System.out.println("Nombre: " + empleado1.nombre);
        System.out.println("Salario mensual: " + empleado1.getSalario());
        System.out.println("Salario anual: " + empleado1.calcularSalarioAnul());
    }
  }

 class Empleado {

    String nombre;
    private double salario;
    
    Empleado(String nombre, double salario) {
      this.nombre = nombre;
      this.salario = salario;
    }
    public double getSalario(){
        return salario;
    }
    public double calcularSalarioAnual(){
        return getSalario() * 12;
    }
 }