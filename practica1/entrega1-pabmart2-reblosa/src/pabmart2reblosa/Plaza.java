package pabmart2reblosa;
/**
 * Clase que representa una plaza de parking, cada una tiene un identificador unico 
 * y pueden estar en diferentes estados.
 * 
 * @author pabmart2
 * @author reblosa
 */
public class Plaza {
	private String idPlaza;
    private Estado estado;

    /**
     * Enum que representa los posibles estados de una plaza.
     */
    public enum Estado {
        DISPONIBLE, OCUPADA, RESERVADA, INOPERATIVA
    }
    
    /**
     * Constructor que crea una plaza con el identificador, el estado la plaza se inicializa en DISPONIBLE.
     * 
     * @param idPlaza identificador de plaza.
     */
    public Plaza(String idPlaza) {
    	if (idPlaza ==  null) {
    		throw new IllegalArgumentException("El ID de la plaza no puede ser nulo");
    	}
        this.idPlaza = idPlaza;
        this.estado = Estado.DISPONIBLE;
    } 
    
    /**
     * Setter del estado de la plaza, tiene en cuenta que el estado no puede ser nulo.
     * 
     * @param estado Estado nuevo de la plaza.
     */
    public void setEstado(Estado estado) {
    	if (estado == null) {
    		throw new NullPointerException("El estado no puede ser nulo");
    	}
    	this.estado = estado;
    } 
    
    /**
     * Getter que devuelve el estado acutal de la plaza.
     * 
     * @return estado actual.
     */
    public Estado getEstado() {
        return this.estado;
    } 
    
    /**
     * Getter del id de la plaza.
     * 
     * @return identificador de la plaza.
     */
    public String getIdPlaza() {
        return this.idPlaza;
    } 
    
    /**
     * Indica si la plaza esta disponible.
     * 
     * @return Devuelve true si la plaza esta disponible, false si no.
     */
    public boolean estaDisponible() {
        return estado == Estado.DISPONIBLE;
    }
    
    /** 
     * Indica si la plaza esta ocupada.
     * 
     * @return True si esta ocupada, false si no.
     */
    public boolean estaOcupada() {
        return estado == Estado.OCUPADA; 
    }
    
    /**
     * Indica si la plaza esta inoperativa.
     * 
     * @return True si esta inoperativa, false si no.
     */
    public boolean estaInoperativa() {
        return estado == Estado.INOPERATIVA;
    }
    
    /**
     * Indica si la plaza esta reservada.
     * 
     * @return True si esta reservada, false si no.
     */
    public boolean estaReservada() {
    	return estado == Estado.RESERVADA;
    }
}
