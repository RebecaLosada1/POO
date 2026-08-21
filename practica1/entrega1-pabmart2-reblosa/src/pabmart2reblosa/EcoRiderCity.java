package pabmart2reblosa;

import java.util.ArrayList;
import fabricante.externo.tarjetas.TarjetaMonedero;
/**
 * Clase principal de EcoRiderSharing desde la que se gestionan todos los parkings, incluye funciones 
 * para administrar parkings y realizar operaciones relacionadas con la ubicacion y disponibilidad de 
 * los parkings
 * 
 * @author reblosa
 * @author pabmart2
 */
public class EcoRiderCity {
	
	private ArrayList<EcoRiderParking> listaparkings;
	private ArrayList<TarjetaMonedero> listatarjetas;
	private double fianza;
	
	/**
	 * Constructor de EcoRiderCity con fianza y saldo inicial especificos.
	 * 
	 * @param fianza Valor de la fianza para el alquiler.
	 * @param saldoInicial Saldo inicial de la tarjeta monedero.
	 */
	public EcoRiderCity(double fianza, double saldoInicial) {
		if (fianza < 0 ) {
			throw new IllegalArgumentException("La fianza no puede ser negativa");
		}
		else if  (saldoInicial < 0) {
			throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
		}
		else {
			listaparkings = new ArrayList<>();
			listatarjetas = new ArrayList<>();
			this.fianza = fianza;
			TarjetaMonedero tarjeta = new TarjetaMonedero("A156Bv09_1zXo894", saldoInicial);
			listatarjetas.add(tarjeta);
		}
	}
	
	/**
	 * Constructor por defecto de EcoRiderCity.
	 * Inicia una lista de parkings con una fianza de 0.0 y crea una tarjeta monedero.
	 */
	public EcoRiderCity() {
		listaparkings = new ArrayList<>();
		listatarjetas = new ArrayList<>();
		this.fianza = 0.0;
		TarjetaMonedero tarjeta = new TarjetaMonedero("A156Bv09_1zXo894");
		listatarjetas.add(tarjeta);
	}
	
	/**
	 * Añade un nuevo parking a la lista de parkings, al sistema.
	 * Se comprueba que no exista ya uno creado con la misma Id.
	 * 
	 * @param parkingNuevo Parking a añadir.
	 * @return True si se ha añadido correctamente, false si ya hay un parking creado con
	 * la misma Id.
	 */
	public boolean agregarParking(EcoRiderParking parkingNuevo) {
		for (EcoRiderParking parking : listaparkings) {
			if (parking.getId().equals(parkingNuevo.getId())) {
	            return false; 
	        }
		}
		listaparkings.add(parkingNuevo);
		return true;
	}
	
	/**
	 * Elimina un parking del sistema segun la Id.
	 * Se comprueba que exista un parking con esa Id.
	 * 
	 * @param parkingAEliminar Parking a eliminar.
	 * @return True si se ha eliminado correctamente.
	 * @throws IllegalArgumentException si no existe parkings con esa Id.
	 */
	public boolean eliminarParking(String id) {
		for(EcoRiderParking parking : listaparkings) {
			if (parking.getId().equals(id)) {
				listaparkings.remove(parking);
				return true;
			}
		}
		throw new IllegalArgumentException("No existe esa Id de parking");
	}
	
	/**
	 * Se obtiene el valor de la fianza actual.
	 * 
	 * @return Valor de la fianza.
	 */
	public double getFianza() {
		return this.fianza;
	}
	
	/**
	 * Establece el valor de la fianza.
	 * 
	 * @param Nuevafianza Nuevo valor de la fianza.
	 */
	public void setFianza(double Nuevafianza) {
		this.fianza = Nuevafianza;
	}
	
	/**
	 * Se obtiene el numero total de parkings.
	 * 
	 * @return Numero de parkings.
	 */
	public int getNumeroTotalParkings() {
		return listaparkings.size();
	}
	
	/**
	 * Se obtiene una lista de todos los parkings que tienen alguna plaza disponible.
	 * 
	 * @return ArrayList de parkings con plazas disponibles.
	 */
	public ArrayList<EcoRiderParking> getParkingsDisponibles() {
		ArrayList<EcoRiderParking> parkingsDisponibles = new ArrayList<>();
		for (EcoRiderParking parking : listaparkings) {
			if (parking.getPlazasDisponibles() > 0) {
				parkingsDisponibles.add(parking);
			}
		}
		return parkingsDisponibles;
	}
	
	/**
	 * Se obtiene una lista de todos los parkings que estan completos.
	 * 
	 * @return ArrayList de los parkings completos.
	 */
	public ArrayList<EcoRiderParking> getParkingsCompletos() {
		ArrayList<EcoRiderParking> parkingsCompletos = new ArrayList<>();
		for (EcoRiderParking parking : listaparkings) {
			if (parking.getPlazasDisponibles() == 0) {
				parkingsCompletos.add(parking);
			}
		}
		return parkingsCompletos;
	}
	
	/**
	 * Se obtiene una lista de todos los parkings que estan operativos.
	 * 
	 * @return ArrayList de los parkings operativos.
	 */
	public ArrayList<EcoRiderParking> getParkingsOperativos() {
		ArrayList<EcoRiderParking> parkingsOperativos = new ArrayList<>();
		for (EcoRiderParking parking : listaparkings) {
			if(parking.esOperativo()) {
				parkingsOperativos.add(parking);
			}
		}
		return parkingsOperativos;
	}
	
	/**
	 * Se obtiene una lista de todos los parkings que tienen plazas inoperativas.
	 * 
	 * @return ArrayList de parkings con plazas inoperativas.
	 */
	public ArrayList<EcoRiderParking> getParkingsPlazasInoperativas() {
		ArrayList<EcoRiderParking> parkingsPlazasInoperativas = new ArrayList<>();
		for (EcoRiderParking parking : listaparkings) {
			if (parking.getPlazasInoperativas() > 0) {
				parkingsPlazasInoperativas.add(parking);
			}
		} 
		return parkingsPlazasInoperativas;
	}
	
	/**
	 * Se obtiene una lista de parkings disponibles en un radio de distancia dada.
	 * 
	 * @param distancia Distancia maxima en la que buscar parkings.
	 * @param coordenadaNueva Coordenadas GPS desde la que buscar
	 * @return ArrayList de parkings cercanos que tienen plazas disponibles
	 */ 
	public ArrayList<EcoRiderParking> getParkingsCercanosDisponibles(double distancia, GPS coordenadaNueva) {
		ArrayList<EcoRiderParking> parkingsCercanosDisponibles = new ArrayList<>();
		for(EcoRiderParking parking : listaparkings) { 
			GPS coordenadaParking = parking.getUbicacion();
			if(coordenadaParking.distanciaA(coordenadaNueva) <= distancia && parking.getPlazasDisponibles() > 0) {
				parkingsCercanosDisponibles.add(parking);
			}
		}
		return parkingsCercanosDisponibles;
	}
}