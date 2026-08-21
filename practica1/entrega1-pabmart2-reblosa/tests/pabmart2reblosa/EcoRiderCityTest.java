package pabmart2reblosa;

/**
 * @author pabmart2
 * @author reblosa
 */

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class EcoRiderCityTest {
	private EcoRiderCity ecoCity;
	private EcoRiderParking ecoParking;
	private GPS ubicacion;
	
	@Before
	public void setUp() {
		ecoCity = new EcoRiderCity(10, 20);
		ecoParking = new EcoRiderParking();
		ubicacion =  new GPS(10, 10);
	}

	@Test
	public void testEcoRiderCityArgumentosValidos() {
		assertEquals(10, ecoCity.getFianza(), 0.01);
	}
	
	@Test
	public void testEcoRiderCitySinArgumentos() {
		ecoCity = new EcoRiderCity();
		assertEquals(0, ecoCity.getFianza(), 0.01);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testEcoRiderCityFianzaInvalida() {
		ecoCity = new EcoRiderCity(-10, 20);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testEcoRiderCitySaldoInicialInvalido() {
		ecoCity = new EcoRiderCity(10, -20);
	}
	
	@Test 
	public void testAgregarParkingValido() {
		assertTrue(ecoCity.agregarParking(ecoParking));
	}
	
	@Test
	public void testAgregarParkingInvalido() {
		ecoCity.agregarParking(ecoParking);
		assertFalse(ecoCity.agregarParking(ecoParking));
	}
	
	@Test
	public void testEliminarParkingValido() {
		ecoCity.agregarParking(ecoParking);
		assertTrue(ecoCity.eliminarParking(ecoParking.getId()));
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testEliminarParkingInvalido() {
		assertTrue(ecoCity.eliminarParking(ecoParking.getId()));
	}
	
	@Test
	public void testGetFianza() {
		assertEquals(10, ecoCity.getFianza(), 0.01);
	}
	
	@Test
	public void testSetFianza() {
		ecoCity.setFianza(20);
		assertEquals(20, ecoCity.getFianza(), 0.01);
	}
	
	@Test (expected = NullPointerException.class)
	public void testSetEcoCityNulo() {
		ecoParking.setEcoCity(null);
	}
	
	@Test
	public void getNumeroTotalParkings() {
		ecoCity.agregarParking(ecoParking);
		assertEquals(1, ecoCity.getNumeroTotalParkings());
	}
	
	@Test
	public void testGetParkingsDisponibles() {
		ecoParking = new EcoRiderParking("P72", "Barcelona", ubicacion, 10, 5);
		ecoCity.agregarParking(ecoParking);
		assertNotNull(ecoCity.getParkingsDisponibles());
		assertEquals(1, ecoCity.getParkingsDisponibles().size());
	}
	
	@Test
	public void testGetParkingsCompletos() {
		ecoParking = new EcoRiderParking("P72", "Barcelona", ubicacion, 10, 5);
		ecoCity.agregarParking(ecoParking);
		assertNotNull(ecoCity.getParkingsCompletos());
		ocuparTodasLasPlazas(ecoParking);
		assertEquals(1, ecoCity.getParkingsCompletos().size());
	}
	 
	@Test
	public void testGetParkingsOpertivos() {
		ecoParking = new EcoRiderParking("P72", "Barcelona", ubicacion, 10, 5);
		ecoCity.agregarParking(ecoParking);
		assertNotNull(ecoCity.getParkingsOperativos());
		assertEquals(1, ecoCity.getParkingsOperativos().size());
	}
	
	@Test
	public void testGetParkingsPlazasInoperativas() {
		ecoParking = new EcoRiderParking("P72", "Barcelona", ubicacion, 10, 5);
		ecoCity.agregarParking(ecoParking);
		cambiarAlgunasPlazasAInoperativas(ecoParking);
		assertNotNull(ecoCity.getParkingsPlazasInoperativas());
		assertEquals(1, ecoCity.getParkingsPlazasInoperativas().size());
		
	}
	@Test
	public void testGetParkingsCercanosDisponibles() {
		ecoParking = new EcoRiderParking("P72", "Barcelona", ubicacion, 10, 5);
		ecoCity.agregarParking(ecoParking);
		assertEquals(1, ecoCity.getParkingsCercanosDisponibles(0.0, ubicacion).size());
	}
	
	@Test
	public void testGetParkingsCercanosDisponiblesCero() {
		ecoParking = new EcoRiderParking("P72", "Barcelona", ubicacion, 10, 5);
		GPS ubicacionNueva = new GPS(20, 20);
		ecoCity.agregarParking(ecoParking);
		assertEquals(0, ecoCity.getParkingsCercanosDisponibles(10, ubicacionNueva).size());
	}
	
	//METODOS AUXILIARES SOLO PARA LOS TESTER
	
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
