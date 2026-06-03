
package ec.edu.espoch.transporteproducto;


public abstract class Vehiculo {
    

    public double calcularDistancia(double velocidad) {
        return velocidad * 1.0;
    }
    
 
    public double calcularDistancia(double velocidad, double tiempo) {
        return velocidad * tiempo;
    }
    
   
    public double calcularDistancia(double velocidad, double tiempo, double eficiencia) {
        return (velocidad * tiempo) * eficiencia;
    }
    
    
    public abstract void transportar();

}
