package pabmartreblosa;
/**
 * Representa una plaza que tiene un cargador para un vehiculo electrico
 * @author reblosa
 * @author pabmart2
 */

public class PlazaConCargador extends Plaza{
	private Cargador cargador;
	
	/**
	 * Constructor para crear una plaza con un cargador especificp
	 * @param id Id de la plaza
	 * @param cargador Cargador que llevara esa plaza
	 * @throws IllegalArgumentException Si el cargador que quieres introducir es nulo
	 */
	public PlazaConCargador(String id, Cargador cargador) {
		super(id);
		if (cargador == null) {
			throw new NullPointerException("El cargador no puede ser nulo");
		}
		this.cargador = cargador;
	}
	
	/**
	 * Calcula el coste de recargar un vehiculo en esta plaza
	 * @param vehiculo Vehiculo para el que se quiere calcular el coste
	 * @return EL coste de la recagrar si el vehiculo es electrico, 0 si es de gasolina
	 */
	public double calcularCosteRecarga(Vehiculo vehiculo) {
		if (vehiculo instanceof ElectricVehicle) {
			ElectricVehicle tesla = (ElectricVehicle) vehiculo;
			return tesla.getCosteRecarga(this.cargador.getPrecio());
		}
		return 0.0;
	}
	
	/**
	 * Se quita el vehiculo de la plaza y se actualiza la tarifa del cargador en el vehiculo,
	 * tambien se guarda la tarifa para cobrarle luego el pago
	 * @return EL vehiculo que ocupaba esa plaza
	 */
	@Override
    public Vehiculo sacarVehiculo() {
        if (this.vehiculo != null && this.vehiculo instanceof ElectricVehicle) {
            ((ElectricVehicle) this.vehiculo).setTarifaCargadorActual(this.cargador.getPrecio());
        }
        return super.sacarVehiculo();
    }
	
	/**
	 * Comprueba si el vehiculo es compatible con la plaza en base al cargador
	 * @param vehiculo EL vehiculo a compribar
	 * @return True si es compatible, False si no es compatible
	 */
	@Override
	public boolean esValidaPara(Vehiculo vehiculo) {
        if (vehiculo == null) {
        	return false;
        }
		return vehiculo.esCompatibleConCargador(this.cargador);
	}
	
	/**
	 * Obtiene el cargador que tieene la plaza
	 * @return cargador Cargador que hay en esa plaza
	 */
	public Cargador getCargador() {
        return cargador;
    } 
	
	/**
	 * Devuelve una representacion en forma de texto
	 * @return Cadena de texto con la informacion
	 */
	@Override
    public String toString() {
        return "PlazaConCargador: " + this.id + ", " + cargador.toString();
    }
	
	/**
	 * Crea una copia y la devuelve, si hay un vehiculo aparcado otambien lo copia
	 * @return Nueva instancia pero igual
	 */
	@Override
    public PlazaConCargador clone() {
        PlazaConCargador clon = new PlazaConCargador(this.id, this.cargador.clone());
        if (this.vehiculo != null) { 
            clon.aparcar(this.vehiculo.clone());
        }
        clon.estado = this.estado;
        return clon;
    }
	
	/**
	 * Compara la plaza con otros objetos
	 * @param obj EL objeto a comparar
	 * @return True si son iguales, False si no
	 */
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null) return false;
	    if (getClass() != obj.getClass()) return false;
	    PlazaConCargador other = (PlazaConCargador) obj;
	    if (!this.id.equals(other.id)) {
	        return false;
	    }
	    if (!this.cargador.equals(other.cargador)) {
	        return false;
	    }

	    return true;
	}
}
