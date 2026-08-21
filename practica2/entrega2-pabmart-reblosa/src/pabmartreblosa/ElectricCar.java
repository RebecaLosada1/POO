package pabmartreblosa;
/**
 * Clase hija de ElectricVehicle y por tanto de Vehicle que representa un coche electrico. Tiene en cuenta el numero de ocupantes, admite corriente continua y corriente alterna
 * @author reblosa
 * @author pabmart2
 */
public class ElectricCar extends ElectricVehicle{
	private static final double CAPACIDAD_MINIMA = 30.0;
    private static final double CAPACIDAD_MAXIMA = 65.0;
    
    /**
     * Constructor para un coche electrico
     * @param id
     * @param marca
     * @param modelo
     * @param matricula 
     * @param consumoMedio
     * @param numOcupantes
     * @param porcentajeCargaBateria
     * @param capacidadBateriaKw 
     */
    public ElectricCar(String id, String marca, String modelo, String matricula, double consumoMedio, int numOcupantes, double porcentajeCargaBateria, double capacidadBateriaKw) {
        super(id, marca, modelo, matricula, consumoMedio, numOcupantes, porcentajeCargaBateria, capacidadBateriaKw);
        validarCapacidad(capacidadBateriaKw);
    }
    /**
     * Constructor para un coche electrico de segunda mano que ya tiene km recorridos
     * @param id
     * @param marca
     * @param modelo
     * @param matricula
     * @param consumoMedio
     * @param numOcupantes
     * @param porcentajeCargaBateria
     * @param capacidadBateriaKw
     */
    public ElectricCar(String id, String marca, String modelo, String matricula, double consumoMedio, int numOcupantes, double kmRecorridos, double porcentajeCargaBateria, double capacidadBateriaKw) {
        super(id, marca, modelo, matricula, consumoMedio, numOcupantes, kmRecorridos, porcentajeCargaBateria, capacidadBateriaKw);
        validarCapacidad(capacidadBateriaKw);
    }
    
    /**
     * Método privado para validar las restricciones del enunciado.
     * @param capacidad Capacidad de la bateria
     * @throws IllegalArgumentException si no cumple los requisitos
     */
    private void validarCapacidad(double capacidad) {
        if (capacidad < CAPACIDAD_MINIMA || capacidad > CAPACIDAD_MAXIMA) {
            throw new IllegalArgumentException("La batería del coche eléctrico debe estar entre " 
                    + CAPACIDAD_MINIMA + " y " + CAPACIDAD_MAXIMA + " kW.");
        }
    }
    
    /**
     * Calcula la fianza a pagar.
     * @param fianza Fianza para el calculo
     * @return La fianza total que tiene que pagar
     */
    @Override
    public double getFianzaAPagar(double fianza) {
        double recargo = fianza * RECARGO_POR_OCUPANTE * getNumOcupantes();
        return fianza + recargo;
    }
    
    /**
     * Calcula el pago total del alquiler del coche
     * @param tasaAlquiler Tasa base por alquiler
     * @return Pago total por el alquiler
     */
    @Override
    public double getPagoAlquiler(double tasaAlquiler) {
    	double costeRecarga = super.calcularCosteRecarga();
    	return tasaAlquiler + costeRecarga;
    }
    
    /**
     * Verifica que sea compatible, como es un coche no tiene problema, mientras sea distinto de null
     * @return True si es compatible, False si no
     */
    public boolean esCompatibleConCargador(Cargador cargador) {
    	return (cargador != null);
    }
    
    /**
	 * Crea una copia y la devuelve, si hay un vehiculo aparcado otambien lo copia
	 * @return Nueva instancia pero igual
	 */
    @Override
    public ElectricCar clone() {
    	ElectricCar clon = new ElectricCar(this.id, this.marca, this.modelo, this.matricula, this.consumoMedio, this.numOcupantes, this.kmRecorridos, this.porcentajeCargaBateria, this.capacidadBateriaKw);
    	clon.kmAlquiler = this.kmAlquiler;
        clon.kmAutonomia = this.kmAutonomia;
        clon.tarifaCargadorActual = this.tarifaCargadorActual;
        return clon;
    }
    
    /**
	 * Devuelve una representacion en forma de texto
	 * @return Cadena de texto con la informacion
	 */
    @Override
    public String toString() {
        return "ElectricCar [id=" + getId() + ", matricula=" + getMatricula() + ", modelo=" + getModelo() + ", bateria=" + getCapacidadBateria() + "kW" + ", carga=" + getPorcentajeBateria() + "%" + ", autonomia=" + getAutonomia() + "km]";
    }
    
    /**
	 * Compara el coche con otros objetos
	 * @param obj EL objeto a comparar
	 * @return True si son iguales, False si no
	 */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;        
        ElectricCar other = (ElectricCar) obj;
        return this.id != null && this.id.equals(other.id);
    }
    
    
    
    
    
}
