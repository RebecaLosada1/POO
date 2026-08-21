package pabmartreblosa;
/**
 * Clase abstracta que representa un Vehiculo Electrico y es hija de Vehiculo. Tiene en cuenta que los coches electricos 
 * tienen un porcentaje de batería y su capacidad y el consumo medio a los 100km.
 * @author reblosa
 * @author pabmart2
 * 
 */
public abstract class ElectricVehicle extends Vehiculo{
	protected double capacidadBateriaKw;
	protected double porcentajeCargaBateria;
	protected double tarifaCargadorActual = 0.0;
	
	
	/**
	 * Constructor para un vehículo eléctrico nuevo
	 * @param id Id del vehiculo
	 * @param marca Marca del vehiculo
	 * @param modelo Modelo del vehiculo
	 * @param matricula Matricula del vehiculo
	 * @param consumoMedio Consumo medio a los 100km
	 * @param numOcupantes Ocupantes del vehiculo
	 * @param porcentajeCargaBateria Porcentaje que tiene la bateria
	 * @param capacidadBateriaKw Capacidad de la bateria
	 * @throws IllegalArgumentException si el porcentaje de la bateria no cumple los requisitos
	 */
	public ElectricVehicle(String id, String marca, String modelo, String matricula, double consumoMedio, int numOcupantes, double porcentajeCargaBateria, double capacidadBateriaKw) {
		super(id, marca, modelo, matricula, consumoMedio, numOcupantes);
		if (porcentajeCargaBateria < 0 || porcentajeCargaBateria > 100) {
            throw new IllegalArgumentException("El porcentaje de batería debe estar entre 0 y 100");
        }
		this.porcentajeCargaBateria = porcentajeCargaBateria;
        this.capacidadBateriaKw = capacidadBateriaKw;
        this.setKmAutonomiaCalculada();
	}
	
	
	/**
	 * Consructor para un vehículo eléctrico de segunda mano
	 * @param id Id del vehiculo
	 * @param marca Marca del vehiculo
	 * @param modelo Modelo del vehiculo
	 * @param matricula Matricula del vehiculo
	 * @param consumoMedio Consumo medio a los 100km
	 * @param numOcupantes Ocupantes del vehiculo
	 * @param kmRecorridos Kilometraje que ya tiene
	 * @param porcentajeCargaBateria Porcentaje que tiene la bateria
	 * @param capacidadBateriaKw Capacidad de la bateria
	 * @throws IllegalArgumentException si el porcentaje de la bateria no cumple los requisitos
	 */
	public ElectricVehicle(String id, String marca, String modelo, String matricula, double consumoMedio, int numOcupantes, double kmRecorridos, double porcentajeCargaBateria, double capacidadBateriaKw) {
        super(id, marca, modelo, matricula, consumoMedio, numOcupantes, kmRecorridos);
        if (porcentajeCargaBateria < 0 || porcentajeCargaBateria > 100) {
            throw new IllegalArgumentException("El porcentaje de batería debe estar entre 0 y 100");
        }
        this.porcentajeCargaBateria = porcentajeCargaBateria;
        this.capacidadBateriaKw = capacidadBateriaKw;
        this.setKmAutonomiaCalculada();
    }
	
	/**
     * Calcula la autonomía basada en la batería.
     */
    private void setKmAutonomiaCalculada() {
    	double kwActuales = this.capacidadBateriaKw * (this.porcentajeCargaBateria / 100.0);
    	super.setKmAutonomia(kwActuales);
    }
    
    public void setTarifaCargadorActual(double tarifa) {
        this.tarifaCargadorActual = tarifa;
    }
    
    /**
     * Calcula el coste de recargar el coche
     * @return Coste total de recarga
     */
    protected double calcularCosteRecarga() {
        double porcentajeFaltante = 100.0 - this.porcentajeCargaBateria;
        double kwhNecesarios = this.capacidadBateriaKw * (porcentajeFaltante / 100.0);
        return kwhNecesarios * this.tarifaCargadorActual; 
    }
    
    /**
     * Realiza un viaje de kilometross especificos, actualiza la autonomia y el porcentaje de la bateria
     * @param km Kilometros que realiza el viaje
     */
    @Override
    public void realizarViaje(double km) {
        super.realizarViaje(km); 
        double kwGastados = (km * this.getConsumoMedio()) / 100.0;
        double porcentajeGastado = (kwGastados / this.capacidadBateriaKw) * 100.0;
        this.porcentajeCargaBateria -= porcentajeGastado;
        if (this.porcentajeCargaBateria < 0) {
            this.porcentajeCargaBateria = 0.0;
        }
        this.setKmAutonomiaCalculada();
    }
    
    /**
     * Recarga al maximo la bateria y actualiza la autonomia
     */
    @Override
    public void recargar() {
        this.setPorcentajeBateria(100.0);
        this.setKmAutonomiaCalculada();
    }
    
    /**
     * Calcula el coste de recarga común para todos los eléctricos.
     * @return Coste total por la recarga
     */
    public double getCosteRecarga(double tarifa) {
        double porcentajeAFaltante = 100 - this.porcentajeCargaBateria;
        return tarifa * this.capacidadBateriaKw * (porcentajeAFaltante / 100.0);
    }
    
    /**
     * Obtiene la capacidad de la bateria
     * @return Capacidad de la bateria
     */
    public double getCapacidadBateria() { 
        return capacidadBateriaKw; 
    }
	/**
	 * Obtiene el porcentaje de carga
	 * @return Carga de la bateria 	
	 */
	public double getPorcentajeBateria() {
		return porcentajeCargaBateria;
	}
    
	/**
	 * Metodo para cambiar el porcentaje de la bateria, actualiza la autonomia
	 * @param bateria Porcentaje de bateria nuevo
	 * @throws illegalArgumentException si no cumple los requisitos
	 */
    public void setPorcentajeBateria(double bateria) { 
    	if (bateria < 0 || bateria > 100) {
            throw new IllegalArgumentException("El porcentaje de batería debe estar entre 0 y 100");
        }
        this.porcentajeCargaBateria = bateria;
        this.setKmAutonomiaCalculada();
    }
    
    /**
	 * Devuelve una representacion en forma de texto
	 * @return Cadena de texto con la informacion
	 */
    @Override
    public String toString() {
        return "id:" + this.id + ", Marca: " + this.marca + ", Matricula: " + this.matricula + ", Modelo: " + this.modelo;
    }
	
	/**
	 * Metodo abstracto que copia el objeto
	 */
	@Override
    public abstract ElectricVehicle clone();
	
	/**
	 * Compara el vehiculo con otros objetos
	 * @param obj EL objeto a comparar
	 * @return True si son iguales, False si no
	 */
	@Override
	public abstract boolean equals(Object obj);
	
}
