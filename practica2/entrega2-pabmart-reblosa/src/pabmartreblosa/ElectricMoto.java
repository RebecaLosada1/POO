package pabmartreblosa;

/**
 * Clase hija de ElectricVehicle y por tanto de Vehicle
 * @author reblosa
 * @author pabmart2
 */
public class ElectricMoto extends ElectricVehicle{
	private static final double DESCUENTO = 0.1;  
	private static final double MIN_CAPACIDAD_BATERIA = 4.0;
    private static final double MAX_CAPACIDAD_BATERIA = 11.0;
	
    /**
     * Constructor para crear una moto electrica con kilometraje cero
     * @param id Id de la moto
     * @param marca Marca de la moto
     * @param modelo Modelo de la moto
     * @param matricula Matricula de la moto
     * @param consumoMedio Consumo medio a los 100km
     * @param numOcupantes Personas en el vehiculo
     * @param porcentajeCargaBateria Porcentaje restante de la bateria de la moto
     * @param capacidadBateriaKw Capacidad que tiene su bateria
     * @throws IllegalArgumentException Si la capacidad de la bateria o el numero de ocupantes no cumple los requisitos
     */
	public ElectricMoto(String id, String marca, String modelo, String matricula, double consumoMedio, int numOcupantes, double porcentajeCargaBateria, double capacidadBateriaKw) {
		super(id, marca, modelo, matricula, consumoMedio, numOcupantes, porcentajeCargaBateria, capacidadBateriaKw);
		if (capacidadBateriaKw < MIN_CAPACIDAD_BATERIA || capacidadBateriaKw > MAX_CAPACIDAD_BATERIA) {
            throw new IllegalArgumentException("La batería de la moto debe estar entre " 
                    + MIN_CAPACIDAD_BATERIA + " y " + MAX_CAPACIDAD_BATERIA + " kW.");
        }	 
		if (numOcupantes > 2) {
			throw new IllegalArgumentException("En la moto tiene que haber 1 o 2 ocupantes solo");
		}
	}
	
	/**
     * Constructor de la moto electrica pero de segunda mano (ya con kilometraje)
     * @param id Id de la moto
     * @param marca Marca de la moto
     * @param modelo Modelo de la moto
     * @param matricula Matricula de la moto
     * @param consumoMedio Consumo medio a los 100km
     * @param numOcupantes Personas en el vehiculo
     * @param kmRecorridos Kilometraje que ya lleva
     * @param porcentajeCargaBateria Porcentaje restante de la bateria de la moto
     * @param capacidadBateriaKw Capacidad que tiene su bateria
     * @throws IllegalArgumentException Si la capacidad de la bateria o el numero de ocupantes no cumple los requisitos
     */
	public ElectricMoto(String id, String marca, String modelo, String matricula, double consumoMedio, int numOcupantes, double kmRecorridos, double porcentajeCargaBateria, double capacidadBateriaKw) {
		super(id, marca, modelo, matricula, consumoMedio, numOcupantes, kmRecorridos, porcentajeCargaBateria, capacidadBateriaKw);
		if (capacidadBateriaKw < MIN_CAPACIDAD_BATERIA || capacidadBateriaKw> MAX_CAPACIDAD_BATERIA) {
            throw new IllegalArgumentException("La batería de la moto debe estar entre " 
                    + MIN_CAPACIDAD_BATERIA + " y " + MAX_CAPACIDAD_BATERIA + " kW.");
        }
	}
	
	/**
	 * Calcula el pago total del alquiler sumando la tasa base y el coste de la recarga
	 * @param tasaAlquiler Precio base de alquiler
	 * @return Coste total
	 */
	@Override
	public double getPagoAlquiler(double tasaAlquiler) {
		double costeWh = super.calcularCosteRecarga();		
		return tasaAlquiler + costeWh;
	}
	
	/**
	 * Calcula la fianza final a pagar aplicando el descuento especifico para la moto
	 * @param fianza Precio base de la fianza
	 * @return Fianza con el descuento
	 */
	@Override
	public double getFianzaAPagar(double fianza) {
		return fianza * (1- DESCUENTO);
	}
	
	/**
	 * Comprueba si la moto es compatible con un cargador, Solo son compatibles con cargadores de tipo ALTERNA.
	 * @param cargador Cargador a comprobar
	 * @return False si el cargador es null o si no es compatible, True si el cargador es compatible
     */
    @Override
    public boolean esCompatibleConCargador(Cargador cargador) {
        if (cargador == null) return false;
        // Solo compatible si el cargador es de Corriente ALTERNA
        return cargador.getTipoCorriente() == Cargador.TipoCorriente.ALTERNA;
    }
	
	/**
     * Crea una copia de la moto y la devuelve
     * @return clon Copia excata de la moto
     */
	@Override
	public ElectricMoto clone() {
        ElectricMoto clon = new ElectricMoto(this.id, this.marca, this.modelo, this.matricula, this.consumoMedio, 
            this.numOcupantes, this.kmRecorridos, this.porcentajeCargaBateria, this.capacidadBateriaKw);
        clon.kmAlquiler = this.kmAlquiler;
        clon.kmAutonomia = this.kmAutonomia;
        clon.tarifaCargadorActual = this.tarifaCargadorActual;
        return clon;
	}
	
	
	/**
	 * Devuelve una representacion de la moto en forma de cadena de texto
	 * @return Cadena de texto con la informacion de la moto
	 */
    @Override
    public String toString() {
        return "ElectricMoto " + super.toString() + "porcentajeCargaBateria: " + porcentajeCargaBateria + "%" + 
        		"capacidadBateriaKw: " + capacidadBateriaKw + " kW"; 
    }
    
    /**
     * Compara la moto con otros objetos
     * @param obj El objeto a comparar
     * @return True si on iguales, False si no lo son
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ElectricMoto other = (ElectricMoto) obj;
        return this.id.equals(other.id);
    }
}
