package cuaduiiejercicio13;

/**
 * Emmanuel Ponce Humildad
 */
public class CuadUIIEjercicio13 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        Car car1 = new Car("Nisan Centra",2006);
        car1.acelerar(15);
        car1.encender();
        car1.acelerar(80); 
        car1.apagar();
        car1.frenar(30);
        car1.frenar(50);
        car1.apagar();
        car1.imprimirEstado();
    }
    
}
