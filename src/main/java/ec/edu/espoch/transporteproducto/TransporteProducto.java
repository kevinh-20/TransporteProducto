
package ec.edu.espoch.transporteproducto;


public class TransporteProducto {

   public static void main(String[] args) {
       
        Vehiculo pruebaCalculo = new Carro(); 
        
        System.out.println("Distancia (solo velocidad 100 km/h): " + pruebaCalculo.calcularDistancia(100) + " km");
        
        
        System.out.println("Distancia (80 km/h * 2.5h): " + pruebaCalculo.calcularDistancia(80, 2.5) + " km");
        
       
        System.out.println("Distancia con eficiencia (90 km/h * 2h * 0.9): " + pruebaCalculo.calcularDistancia(90, 2, 0.9) + " km");
        
        Vehiculo misVehiculos[] = new Vehiculo[3];
        misVehiculos[0] = new Carro();
        misVehiculos[1] = new Moto();
        misVehiculos[2] = new Avion();
        
        for (Vehiculo v : misVehiculos) {
            v.transportar();
        }
    }
}
