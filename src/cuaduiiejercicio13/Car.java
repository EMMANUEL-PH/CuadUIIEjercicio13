package cuaduiiejercicio13;
/**
 * Emmanuel Ponce Humildad
 */
public class Car 
{   
    //campos
    private String modelo; //modelo del vehiculo
    private int anio; //anio del vehiculo
    private int velocidad; //velocidad del vehiculo
    private boolean encendido; //indicador de si esta encendido o apagado el vehiculo

    
    public Car(String modelo, int anio) 
    {
        this.modelo = modelo;
        this.anio = anio;
        this.velocidad = 0; // se inicializa en 0
        this.encendido = false; // se inicializa en apagado
    }
 
    /**
     * enciende el vehiculo
     */
    public void encender()
    {
        this.encendido = true; // enciende el vehiculo
        System.out.println("El Automovil encendio. ");
    }
    
    /**
     * apaga el vehiculo
     */
    public void apagar()
    {
        if(velocidad == 0) //comprueba si es 0 par saber si apagar el vehiculo o indicar error
        {
            encendido = false;
            System.out.println("El Automovil se apago. ");
        }
        else
        {
            System.out.println("El vehiculo no puede apagarse en movimiento.");
        }
    }
    
    /**
     * aumenta la velocidad
     * @param incremento 
     */
    public void acelerar(int incremento)
    {
        if(encendido == true)
        {
            velocidad = velocidad + incremento;
            System.out.println("La velocidad aumentada es: " + velocidad + " k/h");
        }
        else
        {
            System.out.println("El vehiculo debe estar encendido.");
        }
    }
    
    /**
     * Disminuye la velocidad 
     * @param decremento 
     */
    public void frenar(int decremento)
    {
        if((velocidad - decremento) < 0 || decremento < 0) //comprueba que la velocidad no se haga negativa
        {
            System.out.println("la velocidad no puede ser negativa");
        }
        else
        {
            velocidad = velocidad - decremento;
            System.out.println("La velocidad disminuida es: " + velocidad + " k/h");
        }
    }
    
    /**
     * imprime el estado
     */
    public void imprimirEstado()
    {
        System.out.println("\n## Estado actual del vehiculo ##\n");
        System.out.println("Modelo: " + modelo);
        System.out.println("Anio: " + anio);
        System.out.println("Velocidad: " + velocidad + "k/h");
        if(encendido == true) //comprueba si esta encendido o apagado
        {
            System.out.println("Estado: encendido");
        }
        else
        {
            System.out.println("Estado: apagado");
        }
        
    }
}