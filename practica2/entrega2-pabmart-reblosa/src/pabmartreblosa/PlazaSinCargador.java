package pabmartreblosa;
/**
 * Representa una plaza sin cargador para vehiculos electricos
 * @author reblosa
 * @author pabmart2
 */

public class PlazaSinCargador extends Plaza{
	/**
	 * Constuctor para crear plaza sin cargador
	 * @param id Id de la plaza
	 */
	public PlazaSinCargador(String id) {
		super(id);
	}
	
	/**
	 * Calcula el coste de recarga
	 * @param vehiculo Vehiculo a calcular el coste de recarga
	 * @return 0 siemrpe ya que como no tiene cargador no se puede recargar
	 */
	public double calcularCosteRecarga(Vehiculo vehiculo) {
		return 0.0;
	}
	
	/**
	 * Comprueba si un vehiculo es Valido para aparcar en esa plaza
	 * @param vehiculo Vehiculo a comprobar
	 * @return True si es valido, false si no 
	 */
	public boolean esValidaPara(Vehiculo vehiculo) {
		if (vehiculo == null) {
            return false;
        }
		return vehiculo instanceof GasolineVehicle;
	}
	
	/**
	 * Devuelve una representacion en forma de texto
	 * @return Cadena de texto con la informacion
	 */
	@Override
    public String toString() {
        return "PlazaSinCargador: " + this.id;
    }
	
	/**
	 * Crea y devuelve una copia
	 * @return Nueva copia
	 */
	@Override
    public PlazaSinCargador clone() {
        PlazaSinCargador clon = new PlazaSinCargador(this.id);
        if (this.vehiculo != null) { 
            clon.aparcar(this.vehiculo.clone());
        }
        return clon;
    }
	
	/**
	 * Compuebra que la palza sea igual que otro objeto
	 * @return True si son iguales, False si no	
	 */
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null || getClass() != obj.getClass()) return false;
	    PlazaSinCargador other = (PlazaSinCargador) obj;
	    return this.id.equals(other.id);
	}
	
	
}
