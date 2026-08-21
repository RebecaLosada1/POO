package pabmart2reblosa;

/**
 * @author pabmart2
 * @author reblosa
 */

import static org.junit.Assert.*;
import java.util.ArrayList;
import org.junit.Before;
import org.junit.Test;
import fabricante.externo.tarjetas.TarjetaMonedero;
import pabmart2reblosa.Plaza.Estado;


public class EcoRiderParkingTest {
	private GPS gps;
	private EcoRiderParking ecoParking;
	private EcoRiderCity ecoCity;
	private ArrayList<Plaza> plazas;
	private TarjetaMonedero tarjeta;
	
	@Before
	public void SetUpGPS() {
		gps = new GPS(46.3, -45.5);
		ecoParking = new EcoRiderParking("P1", "Centro", gps, 10, 20);
		plazas = ecoParking.getPlazas();
		ecoCity = new EcoRiderCity(10, 100);
		tarjeta = new TarjetaMonedero("A156Bv09_1zXo894", 100);
		ecoParking.setEcoCity(ecoCity);
	}
		
	@Test
	public void testConstructorParkingArgumentosValidos() {
		assertEquals("P1", ecoParking.getId());
		assertEquals("Centro", ecoParking.getNombre());
		assertEquals(gps, ecoParking.getUbicacion());
		assertEquals(10, ecoParking.getNumeroPlazas());
		assertEquals(20, ecoParking.getTamBloque());
	}
	@Test
	public void testConstructorParkingArgumentosNulos() {
		gps = new GPS();
		ecoParking = new EcoRiderParking();
		assertEquals("PXX", ecoParking.getId());
		assertEquals("Por defecto", ecoParking.getNombre());
		assertEquals(0.0, gps.getLatitudGD(), 0.001);
		assertEquals(0.0, gps.getLongitudGD(), 0.001);
		assertEquals(0, ecoParking.getNumeroPlazas());
		assertEquals(0, ecoParking.getTamBloque());
	}
	 
	@Test (expected = NullPointerException.class)
	public void testConstructorParkingIdNulo() {
		ecoParking = new EcoRiderParking(null, "Centro", gps, 10, 20);
	} 
	
	@Test (expected = NullPointerException.class)
	public void testConstructorParkingNombreNulo() {
		ecoParking = new EcoRiderParking("P1", null, gps, 10, 20);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorParkingPlazasNegativas() {
		ecoParking = new EcoRiderParking("P1", null, gps, -10, 20);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorParkingBloquesNegativos() {
		ecoParking = new EcoRiderParking("P1", null, gps, 10, -20);
	}
	
	@Test
	public void testSetIdArgumentoValido() {
		ecoParking.setId("P002");
		assertEquals("P002", ecoParking.getId());
	}
	
	@Test (expected = NullPointerException.class)
	public void testSetIdArgumentoNulo() {
		ecoParking.setId(null);
	}
	
	@Test
	public void testSetNombreArgumentoValido() {
		ecoParking.setNombre("Madrid");
		assertEquals("Madrid", ecoParking.getNombre());
	}
	
	@Test (expected = NullPointerException.class)
	public void testSetNombreArgumentoNulo() {
		ecoParking.setNombre(null);
	}
	
	@Test
	public void testSetUbicacionArgumentosValidos() {
		gps = new GPS(45.6, -34.2);
		ecoParking.setUbicacion(gps);
		assertEquals(gps, ecoParking.getUbicacion());
	}
	
	@Test (expected = NullPointerException.class)
	public void testSetUbicacionArgumentoNulo() {
		ecoParking.setUbicacion(null);
	}
	
	@Test
	public void testSetPrecioValido() {
		ecoParking.setPrecio(20);
		assertEquals(20, ecoParking.getPrecio(), 0.01);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testSetPrecioInvalido() {
		ecoParking.setPrecio(-20);
	}
	
	@Test 
	public void testGetId() {
		assertEquals("P1", ecoParking.getId());
	}
	
	@Test
	public void testGetTamBloque() {
		assertEquals(20,ecoParking.getTamBloque());
	}
	
	@Test 
	public void testGetNombre() {
		assertEquals("Centro", ecoParking.getNombre());
	}
	
	@Test
	public void testGetUbicacion() {
		assertEquals(gps, ecoParking.getUbicacion());
		assertEquals(46.3, ecoParking.getUbicacion().getLatitudGD(), 0.001);
		assertEquals(-45.5, ecoParking.getUbicacion().getLongitudGD(), 0.001);
	}
	
	@Test
	public void testGetPlazas() {
		assertEquals(plazas, ecoParking.getPlazas());
	}
	
	@Test
	public void testGetNumeroPlazas() {
		assertEquals(10, ecoParking.getNumeroPlazas());
	}
	
	@Test
	public void testGetPlazasDisponibles() {
		assertEquals(10, ecoParking.getPlazasDisponibles());
		ocuparTodasLasPlazas(ecoParking);
		assertEquals(0, ecoParking.getPlazasDisponibles());
	}
	
	@Test
	public void testGetPlazasOcupadas() {
		assertEquals(0, ecoParking.getPlazasOcupadas());
		ocuparTodasLasPlazas(ecoParking);
		assertEquals(10, ecoParking.getPlazasOcupadas());
	}
	
	@Test
	public void testGetPlazasInoperativas() {
		assertEquals(0, ecoParking.getPlazasInoperativas());
		cambiarAlgunasPlazasAInoperativas(ecoParking);
		assertEquals(5, ecoParking.getPlazasInoperativas());
	}
	
	@Test
	public void testGetPrecio() {
		ecoParking.setPrecio(50);
		assertEquals(50, ecoParking.getPrecio(), 0.01);
	}
	
	@Test
	public void testTienePlazasDisponiblesTrue() {
		assertTrue(ecoParking.tienePlazasDisponibles());
	}
	
	@Test
	public void testTienePlazasDisponiblesFalse() {
		ocuparTodasLasPlazas(ecoParking);
		assertFalse(ecoParking.tienePlazasDisponibles());
	}
	
	@Test
	public void testEstaCompletoTrue() {
		ocuparTodasLasPlazas(ecoParking);
		assertTrue(ecoParking.estaCompleto());
	}
	
	@Test
	public void testEstaCompletoFalse() {
		assertFalse(ecoParking.estaCompleto());
	}
	
	@Test
	public void testTienePlazasInoperativasTrue() {
		cambiarAlgunasPlazasAInoperativas(ecoParking);
		assertTrue(ecoParking.tienePlazasInoperativas());
	}
	
	@Test
	public void testTienePlazasInoperativasFalse() {
		assertFalse(ecoParking.tienePlazasInoperativas());
		
	}
	
	@Test
	public void testEsOperativoTrue() {
		assertTrue(ecoParking.esOperativo());
	}
	
	@Test
	public void testEsOperativoFalse() {
		for (Plaza plaza : ecoParking.getPlazas()) {
            plaza.setEstado(Plaza.Estado.INOPERATIVA);
        }
		assertFalse(ecoParking.esOperativo());
	}
	
	@Test 
	public void testAlquilarVehiculoTrue() {
		ocuparTodasLasPlazas(ecoParking);
		assertTrue(ecoParking.alquilarVehiculo("P1-P1", tarjeta));
	}
	
	@Test 
	public void testAlquilarVehiculoNoHayPlazas() {
		assertFalse(ecoParking.alquilarVehiculo("P1-P1", tarjeta));
	}
	
	@Test 
	public void testAlquilarVehiculoIdNoExiste() {
		ocuparTodasLasPlazas(ecoParking);
		assertFalse(ecoParking.alquilarVehiculo("Camion", tarjeta));
	}
	
	@Test (expected = NullPointerException.class)
	public void testAlquilarVehiculoNulo() {
		assertFalse(ecoParking.alquilarVehiculo(null, tarjeta));
	}
	
	@Test
	public void testAlquilarVehiculoSaldoInsuficiente() {
		ocuparTodasLasPlazas(ecoParking);
		tarjeta = new TarjetaMonedero("A156Bv09_1zXo894", 10);
		assertFalse(ecoParking.alquilarVehiculo("P1-P1", tarjeta));
	}
	
	@Test
	public void testDevolverVehiculoTrue() {
		assertTrue(ecoParking.devolverVehiculo("P1-P1", tarjeta));
	}
	
	@Test (expected = NullPointerException.class)
	public void testDevolverVehiculoNulo() {
		ecoParking.devolverVehiculo(null, tarjeta);
	}
	 
	@Test
	public void testDevolverVehiculoNoHayPlazas() {
		ocuparTodasLasPlazas(ecoParking);
		assertFalse(ecoParking.devolverVehiculo("P1-P1", tarjeta));
	}
	
	@Test
	public void testDevolverVehiculoNoEncuentraId() {
		assertFalse(ecoParking.devolverVehiculo("Camion", tarjeta));
	}
	
	@Test
	public void testReservarPlazaTrue() {
		assertTrue(ecoParking.reservarPlaza("P1-P1"));
	}
	
	@Test
	public void testReservarPlazaFalse() {
		assertFalse(ecoParking.reservarPlaza("Camion"));
	}
	
	@Test 
	public void testGetEstadoPlazaValido() {
		assertEquals(Estado.DISPONIBLE, ecoParking.getEstadoPlaza("P1-P1"));
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testGetEstadoPlazaNoValido() {
		assertEquals(Estado.DISPONIBLE, ecoParking.getEstadoPlaza("Camion"));
	}
	
	@Test (expected = NullPointerException.class)
	public void testGetEstadoPlazaNulo() {
		assertEquals(Estado.DISPONIBLE, ecoParking.getEstadoPlaza(null));
	}
	
	@Test
	public void testAmpliarParking() {
		ecoParking.ampliarParking();
		assertEquals(30, ecoParking.getNumeroPlazas());
	}
	
	//METODOS AUXILIARES PARA LOS TESTER

	/**
     * Cambia todas las plazas de un parking a OCUPADAS
     */
	private void ocuparTodasLasPlazas(EcoRiderParking parking) {
        for (Plaza plaza : parking.getPlazas()) {
            plaza.setEstado(Plaza.Estado.OCUPADA);
        }
    }
	
	/**
     * Cambia algunas plazas a INOPERATIVAS (la primera mitad)
     */
	private void cambiarAlgunasPlazasAInoperativas(EcoRiderParking parking) {
        int totalPlazas = parking.getPlazas().size();
        for (int i = 0; i < totalPlazas / 2; i++) {
            parking.getPlazas().get(i).setEstado(Plaza.Estado.INOPERATIVA);
        }
    } 
	
}
