package pabmartreblosa;

/**
 * Clase abstracta que representa una plaza de aparcamiento.
 * @author reblosa
 * @author pabmart2
 */
public abstract class Plaza {
	
	protected String id;
    protected EstadoPlaza estado; // Usamos el enum en lugar de un boolean
    protected Vehiculo vehiculo;
    
    /**
     * Enum con los posibles estados de una plaza de aparcamiento.
     */
    public enum EstadoPlaza {
        DISPONIBLE,
        OCUPADA,
        RESERVADA,
        INOPERATIVA 
    } 
    
    public Plaza (String id) {
    	if (id == null) {
    		throw new NullPointerException("El ID de la plaza no puede ser nulo");
    	}
    	this.id = id;
    	this.estado = EstadoPlaza.DISPONIBLE;
    	this.vehiculo = null;
    	
    }
    
    /**
     * Metodo abstracto para calcular el coste de la recarga, porque depende de el vehiculo
     */
    public abstract double calcularCosteRecarga(Vehiculo vehiculo);
     
    /**
     * Método abstracto: Las hijas definirán qué vehículos aceptan.
     */
    public abstract boolean esValidaPara(Vehiculo v);

    /**
     * Metodo para aparcar un vehiculo en una plaza, tiene en cuenta que es pueda hacer
     * @param vehiculo a aparcar
     * @return true si se ha conseguido, false si no 
     */
    public boolean aparcar(Vehiculo vehiculo) {
    	if (vehiculo == null) { 
    		return false;
    	}
    	if (this.estado != EstadoPlaza.DISPONIBLE) {
    		return false;
    	}
    	if( !esValidaPara(vehiculo)) {
    		return false;
    	}
    	
    	this.vehiculo = vehiculo;
    	this.estado = EstadoPlaza.OCUPADA;
    	return true;
    }
    
    /**
     * Saca un vehiculo de una plaza, para alquilar el coche y deja la plaza como disponible
     * @return el vehiculo o null si no ha sido posible
     */
    public Vehiculo sacarVehiculo() {
    	if (getEstado() != EstadoPlaza.OCUPADA || this.vehiculo == null) {
            return null; 
        }
    	Vehiculo vehiculo = this.vehiculo;
        this.vehiculo = null;
        this.estado = EstadoPlaza.DISPONIBLE; 
        return vehiculo;
    }
    
    /**
     * metodo para reservar la plaza si esta disponible
     * @return true si lo ha conseguido false si no
     */
    public boolean reservar() {
        if (this.estado == EstadoPlaza.DISPONIBLE) {
            this.estado = EstadoPlaza.RESERVADA;
            return true;
        }
        return false;
    }
    
    /**
     * Metodo para cambiar el estado de una plaza a INOPERATIVA
     */
    public void setInoperativa() {
        this.estado = EstadoPlaza.INOPERATIVA;
    }

    /**
     * Comprueba si la plaza esta Inoperativa o no
     * @return True si esta INOPERATIVA, False si no
     */
    public boolean estaInoperativa() {
        return this.estado == EstadoPlaza.INOPERATIVA;
    }
    
    /**
     * Metodo para poner la plaza a OPERATIVA, si va con coche sera ocupada y si no ira en disponible
     */
    public boolean setOperativa() {
    	if (this.estado == EstadoPlaza.INOPERATIVA) {
               this.estado = EstadoPlaza.DISPONIBLE;
               return true;
    	}
    	return false;
    }
    
    /**
     * Obtiene el id de la plaza
     * @return id Id de la plaza
     */
    public String getId() { 
    	return id; 
    }
    
    /**
     * Obtiene el estado de la plaza
     * @return estado Estado de la plaza
     */
    public EstadoPlaza getEstado() { 
    	return estado; 
    }
    
    /**
     * Obtiene el vehiculo que esta en la plaza
     * @return vehiculo Vehiculo aparcado
     */
    public Vehiculo getVehiculo() { 
    	return vehiculo; 
    }
    
    /**
	 * Compara la plaza con otros objetos
	 * @param obj EL objeto a comparar
	 * @return True si son iguales, False si no
	 */
    @Override
    public abstract boolean equals(Object obj);
    
    /**
	 * Devuelve una representacion en forma de texto
	 * @return Cadena de texto con la informacion
	 */
    @Override
    public abstract String toString();
    
    /**
     * Metodo abstracto que hace una copia
     */
    @Override
    public abstract Plaza clone();
    
}
