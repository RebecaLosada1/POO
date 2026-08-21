package pabmartreblosa;
/**
 * @author reblosa
 * @author pabmart2
 */

public class Cargador {
	private String id;
	private TipoCorriente corriente;
	private double potenciaRecarga;
	private double precioEurosKWh;
	
	public enum TipoCorriente {
		ALTERNA,
		CONTINUA
	}
	

	/**
	 * Constructor para un cargador cualquiera
	 * @param id Id del cargador
	 * @param tipo El tipo de corriente que va a usar el cargador para saber si es semirrapido o rapido
	 * @param potencia Potencia en KW del cargador
	 * @param tarifa Precio por KWh
	 * @throws NullPointerException Si el id, o el tipo de corriente es null
	 * @throws IllegalArgumentException Si la tarifa es negativa o si la potencia no cumple con sus requisitos
	 */ 
	public Cargador(String id, TipoCorriente tipo, double potencia, double precio) {
		if (id == null) {
			throw new NullPointerException("El ID no puede ser nulo");
		}
        if (tipo == null) {
        	throw new NullPointerException("El tipo de corriente no puede ser nulo");
        }
        if (precio < 0) {
        	throw new IllegalArgumentException("La tarifa no puede ser negativa");
        }
        
        if (tipo == TipoCorriente.ALTERNA) {
            if (potencia < 3.7 || potencia > 22) {
                throw new IllegalArgumentException("La corriente alterna debe tener potencia entre 3.7 y 22 kW");
            }
        } else {
            if (potencia <= 22) {
                throw new IllegalArgumentException("La corriente continua debe tener potencia mayor de 22 kW");
            }
        }
        
        this.id = id;
        this.corriente= tipo;
        this.potenciaRecarga = potencia;
        this.precioEurosKWh = precio;
        
    }
	
	/**
	 * Método que si es corriente cntinua y tiene una potencia de recarga mayor a 22 se considera rapido
	 * @return true si el cargador tiene carga rapida, false si no
	 */
	public boolean esCargaRapida() {
	    return this.corriente == TipoCorriente.CONTINUA && this.potenciaRecarga > 22;
	}
	
	/**
	 * Metodo que si es corriente alterna y la potencia de recarga esta entre 3,7 y 22 considera semirrapido
	 * @return true si es semirrapido false si no
	 */
	public boolean esCargaSemirapida() {
	    // Según enunciado: entre 3.7 y 22kW y Alterna
	    return this.corriente == TipoCorriente.ALTERNA && (this.potenciaRecarga >= 3.7 && this.potenciaRecarga <= 22);
	}
	
	
	/**
	 * Obtiene el id del cargador
	 * @return this.id Id del cargador
	 */
	public String getId() {
		return this.id;
	}
	
	/**
	 * Obtiene el tipo de corriente del cargador
	 * @return this.corriente Alterna o continua
	 */
	public TipoCorriente getTipoCorriente() {
		return this.corriente;
	}
	/**
	 * Obtiene la potencia del cargador
	 * @return potenciaRecarga potencia de recarga
	 */
	public double getPotenciaRecarga() {
		return this.potenciaRecarga;
	}
	
	/**
	 * Obtieen el precio a que cobra el KWh
	 * @return precioEurosKwh
	 */
	public double getPrecio() {
		return this.precioEurosKWh;
	}
	
	/**
	 * Devuelve una representacion en forma de cadena
	 * @return Cadena con toda la informacion
	 */
	@Override
	public String toString() {
		return "Cargador [id=" + id + ", tipo=" + corriente + ", potencia=" + potenciaRecarga + " kW, tarifa=" + precioEurosKWh + " €/kWh]";
	}
	
	/**
	 * Crea una copia del cargador y la devuelve
	 * @return Nuevo objeto con los mismos valores 
	 */
	@Override
    public Cargador clone() {
        return new Cargador(this.id, this.corriente, this.potenciaRecarga, this.precioEurosKWh);
    }
	
	/**
	 * Compara el cargador con otros objetos para ver si son iguales
	 * @param cargador EL objeto a comparar
	 * @return True si son igualees y False si no son iguales
	 */
	@Override 
	public boolean equals(Object cargador) {
		if (this == cargador) {
            return true;
        }
		if (cargador == null || getClass() != cargador.getClass()) {
            return false;
        }
		Cargador otro = (Cargador) cargador;
		return (this.id != null && this.id.equals(otro.id)) && (this.corriente == otro.corriente) && Double.compare(this.potenciaRecarga, otro.potenciaRecarga) == 0 &&  Double.compare(this.precioEurosKWh, otro.precioEurosKWh) == 0;
	}
}


