package pabmart2reblosa;
import java.util.ArrayList;

import fabricante.externo.tarjetas.TarjetaMonedero;
import pabmart2reblosa.Plaza.Estado;

/**
 * Clase que representa un parking, con su id, nombre, tamaño de bloque ubicacion y plazas. 
 * @author pabmart2
 * @author reblosa
 */
public class EcoRiderParking {
	private String id;
	private String nombre;
	private int tamBloque;
	private GPS ubicacion;
	private ArrayList<Plaza> plazas;
	private static final String CredencialSaldoInicialCargarSaldo = "A156Bv09_1zXo894";
	private static final String CredencialDescontarDelSaldo = "6Z1y00Nm31aA-571";
	private double precio;
	private EcoRiderCity ecoCity;
	
	/**
	 * Constructor de un parking con los valores que se pasan como parámetros y se asigna cada uno a su atributo correspondiente. Se inicializa el
	 * ArrayList de las plazas con el tamaño que se haya pasado en numPlazasInicial y por defecto ponemos el precio en 10.
	 * 
	 * @param id del parking.
	 * @param nombre.
	 * @param ubicacion.
	 * @param numPlazasInicial.
	 * @param tamBloque.
	 * 
	 * @throws IllegalArgumentException si el numero de plazas o bloque es menor que 0, no puede ser negativo.
	 * @throws NullPointerException si el id o el nombre son nulos.
	 * 
	 */
	public EcoRiderParking(String id, String nombre, GPS ubicacion, int numPlazasInicial, int tamBloque) {
		if (numPlazasInicial < 0 || tamBloque < 0) {
			throw new IllegalArgumentException("El numero de plazas y bloque no puede ser negativo");
		}
		else if (id == null ){
			throw new NullPointerException("El id no puede ser nulo");
		}
		else if (nombre == null ){
			throw new NullPointerException("El nombre no puede ser nulo");
		}
		else {
			this.id = id;
			this.nombre = nombre; 
			this.ubicacion = ubicacion;
			this.tamBloque = tamBloque;
			plazas = new ArrayList<>();   
	
			for (int i = 1; i <= numPlazasInicial; i++) {
				plazas.add(new Plaza(id + "-P" + i));
			}
			this.precio = 10;
		}
	}
	
	/**
	 * Constructor de un parking con los valores por defecto. Se crea un GPS con coordenadas nulas que se asigna a la ubicación,
	 * un identificador inexistente, nombre de "Por Defecto", se crea un arraylist de las plazas vacío y sin tamaño explícito y precio 10 
	 * de alquilar un vehículo como en todos los casos.
	 */
	public EcoRiderParking() {
		GPS gps = new GPS();
		this.id = "PXX";
		this.nombre = "Por defecto";
		this.ubicacion = gps;
		this.plazas = new ArrayList<>();
		this.tamBloque = 0;
		this.precio = 10;
		
	}
	
	/**
	 * Funcion que permite cambiar el id del aparcamiento y comprueba que no sea nulo.
	 * 
	 * @param idNuevo a cambiar.
	 */
	public void setId(String idNuevo) {
		if(idNuevo == null) {
			throw new NullPointerException("El id no puede ser nulo");
		}
		else { this.id = idNuevo; }
		
	}
	
	/**
	 * Setter que te permite cambiar el nombre del parking.
	 * 
	 * @param nuevo nombre para el parking.
	 */
	public void setNombre(String NuevoNombre) {
		if (NuevoNombre == null) {
			throw new NullPointerException("El nombre no puede ser nulo");
		}
		else { this.nombre = NuevoNombre; }
	}
	
	/**
	 * Setter que permite cambiar la ubicacion del parking, comprueba que sea no nula.
	 * 
	 * @param nueva ubicacion.
	 */
	public void setUbicacion(GPS NuevaUbicacion) {
		if (NuevaUbicacion == null) {
			throw new NullPointerException("El argumento no puede ser nulo");
		}
		else { this.ubicacion = NuevaUbicacion; }
	}
	
	/**
	 * Setter que cambia el precio a uno diferente y comprueba que no sea negativo.
	 * 
	 * @param nuevoPrecio.
	 */
	public void setPrecio(double nuevoPrecio) {
		if (nuevoPrecio < 0) {
			throw new IllegalArgumentException("El precio no puede ser negativo");
		}
		else { this.precio = nuevoPrecio; }
	}
	
	/**
     * Setter para asignar la instancia de EcoRiderCity al parking.
     * Es necesario para que los métodos de alquilar y devolver puedan acceder a la fianza.
     * * @param ecoCity la instancia de la ciudad.
     */
    public void setEcoCity(EcoRiderCity ecoCity) {
    	if (ecoCity == null) {
    		throw new NullPointerException("EcoRiderCity no puede ser nulo");
    	}
        this.ecoCity = ecoCity;
    }
   
	/**
	 * Getter que te devuelve el id del aparcamiento.
	 * 
	 *  @return identificador del aparcamiento.
	 */
	public String getId() {
		return this.id;
	}
	
	/**
	 * Getter que devuelve el tamaño del bloque.
	 * 
	 * @return tamaño del bloque.
	 */
	public int getTamBloque() {
		return this.tamBloque;
	}
	
	/**
	 * Funcion que te devuelve el nombre del parking.
	 * 
	 * @return el nombre del parking.
	 */
	public String getNombre() {
		return this.nombre;
	}
	
	/**
	 * Getter que devuelve la ubicacion.
	 * 
	 * @return la ubicacion.
	 */
	public GPS getUbicacion() {
		return this.ubicacion;
	}
	
	/**
	 * Getter que devuelve el array que contiene las plazas.
	 * 
	 * @return Array de las plazas.
	 */
	public ArrayList<Plaza> getPlazas () {
		return this.plazas;
	}
	
	/** Getter para saber el número total de plazas, devuelve el tamaño del array list de las plazas.
	 * 
	 * @return número total de plazas.
	 */
    public int getNumeroPlazas() {
        return this.plazas.size();  
    }
   
    /**
     * Getter para saber el número de plazas disponibles, recorre el arraylist de las plazas y por cada una de ellas
     * que esté disponible aumenta en uno plazasDisponibles.
     * 
     * @return numero de plazas disponibles.
     */
    public int getPlazasDisponibles() {
        int plazasDisponibles = 0;
        for (Plaza plaza : plazas) {
            if (plaza.getEstado() == Plaza.Estado.DISPONIBLE) {
                plazasDisponibles++;
            }
        }
        return plazasDisponibles;
    }
    
    /**
     * Getter para saber el numero de plazas ocupadas, recorre el array list de las plazas y comprueba si esta ocupada
     * cada una de ellas, en caso de que si incrementa en 1 el contador plazasOcupadas.
     * 
     * @return numero de plazas ocupadas.
     */
    public int getPlazasOcupadas() {
        int plazasOcupadas = 0;
        for (Plaza plaza : plazas) {
            if (plaza.getEstado() == Plaza.Estado.OCUPADA) {
                plazasOcupadas++;
            }
        }
        return plazasOcupadas;
    }
    
    /**
     * Getter que devuelve el numero de plazas inoperativas recorriendo el arraylist y sumando uno al contador cada vez
     * que el estado de una de ellas es inoperativa.
     * 
     * @return numero de plazas inoperativas
     */
    public int getPlazasInoperativas() {
        int plazasInoperativas = 0;
        for (Plaza plaza : plazas) {
            if (plaza.getEstado() == Plaza.Estado.INOPERATIVA) {
                plazasInoperativas++;
            }
        }
        return plazasInoperativas;
    }
   
    /**
     * Getter que devuelve el precio de alquilar un vehículo, es el dinero que descontamos del saldo de la tarjeta.
     * 
     * @return precio
     */
    public double getPrecio() {
    	return this.precio;
    }
    
    /**
     * Funcion que llama al getter del numero de plazas disponibles y segun haya mas de 0 o no devuelve true or false.
     * 
     * @return true si hay disponibles, false si no.
     */
    public boolean tienePlazasDisponibles() {
        return getPlazasDisponibles() > 0;
    }
    
    /**
     * 
     * Funcion que llama al getter del numero de plazas disponibles y si hay 0 es que esta completo.
     * 
     * @return true si esta completo, false si no.
     */
    public boolean estaCompleto() {
        return getPlazasDisponibles() == 0;
    }
    
    /**
     * Funcion que llama al getter del numero de plazas operativas y segun haya mas de 0 o no devuelve true or false.
     * 
     * @return true si hay plazas inoperativas, false si no las hay.
     */
    public boolean tienePlazasInoperativas() {
        return getPlazasInoperativas() > 0;
    }

    /**
     * Funcion que si alguna plaza es no inoperativa lo consideramos operativo y si todas son inoperativas lo
     * consideramos no operativo.
     * 
     * @return true si el parking es operativo, false si no.
     */
    public boolean esOperativo() {
    	for (Plaza plaza : plazas) {
    		if (!plaza.estaInoperativa()) {
    			return true;
    		}
    	}
    	return false;
    }
    
    /**
     * Alquila un vehículo (ocupa una plaza disponible). Se busca el id de la plaza que se quiere alquilar y si está en el vector y está ocupada
     * (hay un coche que se puede alquilar) le descuenta del saldo la fianza y el precio, cambia el estado de la plaza a disponible y devuelve true.
     * En caso de que no se haya podido devuelve false.
     * 
     * @param idPlaza identificador de la plaza.
     * @param tarjeta la tarjeta sobre la que se van a cobrar la fianza y el precio.
     * 
     * @return true si se realizó correctamente, false si no ha sido posible.
     */
    public boolean alquilarVehiculo(String idPlaza, TarjetaMonedero tarjeta) {
    	if (idPlaza == null) {
    		throw new NullPointerException("El Id de plaza no puede ser nulo");
    	}
    	else {
    		for (Plaza plaza : plazas) {
	            if (plaza.getIdPlaza().equals(idPlaza) && plaza.getEstado() == Plaza.Estado.OCUPADA) {
	                if (tarjeta.getSaldoActual() >= (precio + ecoCity.getFianza())) {
	                	tarjeta.descontarDelSaldo(CredencialDescontarDelSaldo, ecoCity.getFianza());
	                	tarjeta.descontarDelSaldo(CredencialDescontarDelSaldo, precio);
	                	plaza.setEstado(Plaza.Estado.DISPONIBLE);
	                	return true;
	                }
	            }
    		}
    		return false;
    	}
    }

    /**
     * Devuelve un vehículo en una plaza (debe estar disponible) cambiando el estado a ocupado. Devolvemos la fianza al saldo de la tarjeta.
     * 
     * @param idPlaza identificador de la plaza.
     * @param tarjeta en la cual se va a devolver el dinero de la fianza.
     * 
     * @return true si se realizó correctamente, false si no ha sido posible.
     */
    public boolean devolverVehiculo(String idPlaza, TarjetaMonedero tarjeta) {
    	if (idPlaza == null) {
    		throw new NullPointerException("El Id de plaza no puede ser nulo");
    	}
    	else {
    		for (Plaza plaza : plazas) { 
	            if (plaza.getIdPlaza().equals(idPlaza) && plaza.getEstado() == Plaza.Estado.DISPONIBLE) {
	                plaza.setEstado(Plaza.Estado.OCUPADA);
	                tarjeta.recargaSaldo(CredencialSaldoInicialCargarSaldo, ecoCity.getFianza());
	                return true;
	            }
    		}
    		return false;
    	}
    }
    
    /**
     * Reserva una plaza segun el id, (debe estar disponible), recorre el ArrayList y si esta en plazas y su estado es disponible lo cambia a 
     * ocupado porque lo reserva y devuelve true si ha salido bien.
     * 
     * @param idPlaza.
     * @return true si ha conseguido reservar la plaza, false si no.
     */
    public boolean reservarPlaza(String idPlaza) {
        for (Plaza plaza : plazas) {
            if (plaza.getIdPlaza().equals(idPlaza) && plaza.getEstado() == Plaza.Estado.DISPONIBLE) {
                plaza.setEstado(Plaza.Estado.RESERVADA);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Dado un idPlaza devolvemos el estado de la plaza que se corresponde a ese id, si es que existe y cmprueba que el identificador no sea nulo.
     * 
     * @param idPlaza
     * @return el estado de la plaza correspondiente, un IllegalArgumentException si no existe una plaza con ese id.
     */
    public Estado getEstadoPlaza(String idPlaza) {
        if (idPlaza == null) {
            throw new NullPointerException("Identificador de plaza no válido: " + idPlaza);
        }
        else { 
        	for (Plaza plaza : plazas) {
	            if (plaza.getIdPlaza().equals(idPlaza)) {
	            	return plaza.getEstado();
	            }
	        }
	        throw new IllegalArgumentException("No existe la plaza con id: " + idPlaza);
        }
    }
    
    /**
     * Funcion para ampliar el parking un tamaño de bloque. Añadimos tamBloque plazas a el ArrayList de las plazas.
     */
    public void ampliarParking() {
        int inicio = plazas.size() + 1;
        for (int i = 0; i < tamBloque; i++) {
            plazas.add(new Plaza(id + "-P" + (inicio + i)));
        }
    }
}