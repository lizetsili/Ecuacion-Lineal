
package ecuacionlineal;
import java.util.Scanner;
public class EcuacionLineal {
    //atributos
    private double a;
    private double b;
    private double c;
    private double d;
    private double e;
    private double f;
    //metodos
    public EcuacionLineal(double a, double b, double c, double d, double e, double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }
    public boolean tieneSolucion() {
        return (a * d - b * c) != 0;
    }

    public double getX() {
        if (!tieneSolucion()) {// indica que no hay solución
        }
        return (e * d - b * f) / (a * d - b * c);
    }

    public double getY() {
        if (!tieneSolucion()) {
            return Double.NaN; //indica que no hay solución
        }
        return (a * f - e * c) / (a * d - b * c);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double a = 1.0, b = 2.0, c = 2.0, d = 4.0, e = 4.0, f = 5.0;
        EcuacionLineal ecuacion = new EcuacionLineal(a, b, c, d, e, f);

        if (ecuacion.tieneSolucion()) {
            double x = ecuacion.getX();
            double y = ecuacion.getY();
            System.out.println("x = " + x + ", y = " + y);
        } else {
            System.out.println("La ecuacion no tiene solucion.");
        }
    }
    
}
