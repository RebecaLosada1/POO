package pabmartreblosa;
/**
 * Clase abstracta que representa un vehiculo generico
 * @author reblosa
 * @author pabmart2
 */
public abstract class Vehiculo {
	protected String id;
	protected String marca;
	protected String modelo;
	protected String matricula;
	protected double consumoMedio;
	protected int numOcupantes;
	protected double kmRecorridos;
	protected double kmAlquiler;
	protected double kmAutonomia;
	protected static final double RECARGO_POR_OCUPANTE = 0.05;   // 5%
	
	/**
	 * Constructor que crea un Vehiculo nuevo, por tanto kmRecorridos = 0
	 * @param id Id del vehiculo
	 * @param marca Marca del vehiculo
	 * @param modelo Modelo del vehiculo
	 * @param matricula Matricula del vehiculo
	 * @param consumoMedio Consumo medio a los 100km
	 * @param numOcupantes Ocupantes del vehiculo
	 * @throws IllegalArgumentException si el consumo medio o el numero de ocupantes no cumplen los requisitos
	 * @throws NullPointerException si los Strings son nulos
	 */
	public Vehiculo(String id, String marca, String modelo, String matricula, double consumoMedio, int numOcupantes) {
		if (id == null || marca == null || modelo == null || matricula == null) {
            throw new NullPointerException("Los atributos id, marca, modelo y matricula no pueden ser nulos.");
        }
        if (consumoMedio < 0) {
            throw new IllegalArgumentException("El consumo medio debe ser mayor o igual que 0");
        }
        if (numOcupantes <= 0 || numOcupantes > 5) {
            throw new IllegalArgumentException("El vehículo debe tener al menos 1 ocupante y no puede tener más de 5");
        }
		this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.matricula = matricula;
        this.consumoMedio = consumoMedio;
        this.numOcupantes = numOcupantes;
        this.kmRecorridos = 0.0;
        this.kmAlquiler = 0.0;
        this.kmAutonomia = 0.0;
    }
	/**
	 * Constructor que crea un Vehiculo, en este caso cabe la posibilidad de que el vehiculo sea de segunda mano y ya tenga kmRecorridos
	 * @param id Id del vehiculo
	 * @param marca Marca del vehiculo
	 * @param modelo Modelo del vehiculo
	 * @param matricula Matricula del vehiculo
	 * @param consumoMedio Consumo medio a los 100km
	 * @param numOcupantes Ocupantes del vehiculo
	 * @param kmRecorridos Kilometraje ya hecho
	 * @throws IllegalArgumentException si los kilometros ya recorridos no cumplen los requisitos
	 */
	public Vehiculo(String id, String marca, String modelo, String matricula, double consumoMedio, int numOcupantes, double kmRecorridos) {
		this(id, marca, modelo, matricula, consumoMedio, numOcupantes);
		if (kmRecorridos < 0) {
            throw new IllegalArgumentException("Los kilómetros recorridos no pueden ser negativos.");
        }
        this.kmRecorridos = kmRecorridos; 
    }
    
	/**
     * Setter para calcular la autonomia
     * @param capacidad
     */
    protected void setKmAutonomia(double capacidad) {
        if (this.consumoMedio > 0) {
            this.kmAutonomia = (capacidad / this.consumoMedio) * 100;
        }
        else {
        	this.kmAutonomia = 0.0; }
    }
    
    /**
     * Calcula la fianza que hay que pagar
     * @param fianza Precio base fianza
     * @return  Pago fianza total
     */
    public abstract double getFianzaAPagar(double fianza);
    
    /**
     * Calcula el pago que hay que cobrar segun el precio del alquiler
     * @param tasaAlquiler Tasa base del alquiler
     * @return Pago alquiler total
     */
    public abstract double getPagoAlquiler(double tasaAlquiler);
    
    /**
     * Valida si el cargador es compatible ccon el vehiculo
     * @param cargador Cargador a validar
     * @return True si es compatible, False si no
     */
    public abstract boolean esCompatibleConCargador(Cargador cargador);
  
    /**
     * Rellena el depósito o carga la batería al máximo para el siguiente cliente.
     */
    public abstract void recargar();
    
    /**
     * Metodo para cuando se realice un viaje, se actualizan los km del alquiler y se suma al total
     * @param kms Realizados en este trayecto.
     */
    public void realizarViaje(double kms) {
        if (kms < 0) { 
             throw new IllegalArgumentException("No se pueden recorrer kilómetros negativos");
        }
        
        this.kmAlquiler += kms;       
        this.kmRecorridos += kms;    
    }
    
    /**
     * Obtiene la id del vehiculo
     * @return String que contiene id del vehículo
     */
    public String getId() {
    	return id;
    }
    
    /**
     * Obtienela marca del vehiculo
     * @return String que contiene la marca
     */
    public String getMarca() {
    	return marca;
    }
    
    /**
     * Obtiene el modelo del vehiculo
     * @return String que contiene el modelo
     */
    public String getModelo() {
    	return modelo;
    }
	
    /**
     * Obtiene la matricula del vehiculo
     * @return String que contiene la matricula
     */
    public String getMatricula() {
    	return matricula;
    }
    
    /**
     * Obtiene el consumo medio del vehiculo
     * @return double del consumo medio
     */
    public double getConsumoMedio() {
    	return consumoMedio;
    }
    
    /**
     * Obtiene el numero de ocupantes de un vehiculo
     * @return int del numero de ocupantes
     */
    public int getNumOcupantes() {
    	return numOcupantes;
    }
   
    /**
     * Obtiene los kilometros recorridos por el vehiculo
     * @return numero de kilometros recorridos
     */
    public double getKmRecorridos() {
    	return kmRecorridos;
    }
    
    /**
     * Obtiene los kilometros de autonomia del vehiculo
     * @return double de los kilometros de autonomia
     */
    public double getAutonomia() {
    	return kmAutonomia;
    }
    
    /**
     *Obtiene los kilometros del alquiler
     * @return los km del alquiler
     */
    public double getKmAlquiler() {
    	return kmAlquiler;
    }
    
    /**
	 * Devuelve una representacion en forma de texto
	 * @return Cadena de texto con la informacion
	 */
    @Override
    public abstract String toString();
    
    /**
	 * Compara el vehiculo con otros objetos
	 * @param obj EL objeto a comparar
	 * @return True si son iguales, False si no
	 */
    @Override
    public abstract boolean equals(Object obj);
    
    /**
     * Crea una copia del objeto
     */
    @Override
    public abstract Vehiculo clone();
    
}
