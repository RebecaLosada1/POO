package pabmartreblosa;
/**
 * Clase hija de Vehiculo que representa un Vehiculo de gasolina. Tiene en cuenta la capacidad del deposito fija
 * el nuemro de ocupantes y los litros de gasolina en el momento
 * @author reblosa
 * @author pabmart2
 */
public class GasolineVehicle extends Vehiculo {
	private static final double CAPACIDAD_DEPOSITO = 45.0;
	private static final double PRECIO_GASOLINA_LITRO = 1.5;	
	private double litrosActuales;
	
	/**
     * Constructor para crear un nuevo vehículo de gasolina
     * @param id Identificador único del vehículo
     * @param marca Marca del fabricante
     * @param modelo Modelo del vehículo
     * @param matricula Matrícula del vehículo
     * @param consumoMedio Consumo medio en litros a los 100 km
     * @param numOcupantes Numero de personas
     */
	public GasolineVehicle(String id, String marca, String modelo, String matricula, double consumoMedio, int numOcupantes) {
		super(id, marca, modelo, matricula, consumoMedio, numOcupantes);
		super.setKmAutonomia(CAPACIDAD_DEPOSITO);
		this.litrosActuales = CAPACIDAD_DEPOSITO;
	}
	/**
     * Constructor para crear un vehículo de gasolina existente (con kilómetros recorridos).
     * Inicializa el vehículo con el depósito lleno.
     * @param id Id del vehículo.
     * @param marca Marca del vehiculo
     * @param modelo Modelo del vehículo
     * @param matricula Matrícula del vehículo
     * @param consumoMedio Consumo medio en litros a los 100 km
     * @param numOcupantes Numero de personas
     * @param kmRecorridos Kilómetros acumulados del vehículo
     */
	public GasolineVehicle(String id, String marca, String modelo, String matricula, double consumoMedio, int numOcupantes, double kmRecorridos) {
		super(id, marca, modelo, matricula, consumoMedio, numOcupantes, kmRecorridos);
		super.setKmAutonomia(CAPACIDAD_DEPOSITO);
		this.litrosActuales = CAPACIDAD_DEPOSITO; 
	} 
	
	/**
	 * Calcula los litros gastados basados en el consumo medio y los kilometros recorridos
	 * @param km Kilometros recorridos
	 */
	@Override
	public void realizarViaje (double km) {
		super.realizarViaje(km);
		double litrosGastados = (km * this.getConsumoMedio()) / 100.0;
		this.litrosActuales -= litrosGastados;
		if (this.litrosActuales < 0) {
			this.litrosActuales = 0.0;
		}
		super.setKmAutonomia(this.litrosActuales);
	}
	
	/**
	 * Valida si es compatible con un cagador
	 * @param cargador Cargador a comprobar
	 * @return Siempre False ya que uno de gasolina no puede tener un cargador
	 */
	public  boolean esCompatibleConCargador(Cargador cargador) {
		return false; 
	}
	
	/**
	 * Rellena el deposito de gasolina al maximo de la capacidad
	 */
	public void recargar() {
		this.litrosActuales = CAPACIDAD_DEPOSITO;
		super.setKmAutonomia(this.litrosActuales);
	}
	
	/**
	 * Calcula la fianza a pagar aplcando el recargo por ocupante
	 * @param fianza Importe base de la fianza
	 * @return Importe total de la fianza
	 */
	@Override
	public double getFianzaAPagar(double fianza) {
		double incremento = fianza * RECARGO_POR_OCUPANTE * this.getNumOcupantes();
		return fianza + incremento;
	}
	
	/**
	 * Calcula el coste total del alquiler
	 * @param tasaAlquiler Tasa base del alquiler
	 * @return Coste total
	 */
	@Override
	public double getPagoAlquiler(double tasaAlquiler) {
		double litrosARellenar = CAPACIDAD_DEPOSITO - this.litrosActuales;
		double costeGasolina = litrosARellenar * PRECIO_GASOLINA_LITRO;
		
		return tasaAlquiler + costeGasolina;
	}
	
	/**
	 * Crea una copia y la devuelve, si hay un vehiculo aparcado otambien lo copia
	 * @return Nueva instancia pero igual
	 */
	@Override
    public GasolineVehicle clone() {
		GasolineVehicle clon = new GasolineVehicle(this.id, this.marca, this.modelo, this.matricula, this.consumoMedio, this.numOcupantes, this.kmRecorridos);
        clon.litrosActuales = this.litrosActuales;
        clon.kmAlquiler = this.kmAlquiler; 
        clon.kmAutonomia = this.kmAutonomia;
        return clon;
	} 
	
	/**
	 * Devuelve una representacion en forma de texto
	 * @return Cadena de texto con la informacion
	 */
	@Override
    public String toString() {
		return "GasolineVehicle: id: " + this.id + ", Marca: " + this.marca + ", modelo: " + this.modelo
				+ ", matricula: " + this.matricula + ", Litros:" +  litrosActuales + ", capacidad: " + CAPACIDAD_DEPOSITO;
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
	    GasolineVehicle other = (GasolineVehicle) obj;
	    return this.id.equals(other.id);
	}
}