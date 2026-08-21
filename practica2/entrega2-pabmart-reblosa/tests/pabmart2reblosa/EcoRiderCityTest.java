package pabmart2reblosa;

/**
 * @author pabmart2
 * @author reblosa
 */

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import pabmartreblosa.EcoRiderCity;
import pabmartreblosa.EcoRiderParking;
import pabmartreblosa.ElectricMoto;
import pabmartreblosa.GPS;
import pabmartreblosa.Plaza;


public class EcoRiderCityTest {
	private EcoRiderCity ecoCity;
	private EcoRiderParking ecoParking;
	private GPS ubicacion;
	private ElectricMoto moto;
	
	@Before
	public void setUp() {
		ecoCity = new EcoRiderCity("Valladolid", 10, 20);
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
		ecoCity = new EcoRiderCity("Valladolid", -10, 20);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testEcoRiderCitySaldoInicialInvalido() {
		ecoCity = new EcoRiderCity("Valladolid", 10, -20);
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
	public void testGetId() {
		assertEquals("Valladolid", ecoCity.getId());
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
		ecoParking = new EcoRiderParking("P72", "Barcelona", ubicacion, 1, 1);
		ecoCity.agregarParking(ecoParking);
		assertNotNull(ecoCity.getParkingsCompletos());
		ecoParking.reservarPlaza("P-100");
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
	
	@Test
    public void testGetParkingCercanosDisponiblesLlenos() {
        EcoRiderParking pLleno = new EcoRiderParking("P-LLeno", "Centro", ubicacion, 0, 0);
        ecoCity.agregarParking(pLleno);
        pLleno.reservarPlaza("P-100");
        assertEquals(0, pLleno.getPlazasDisponibles());
        assertEquals(0, ecoCity.getParkingsCercanosDisponibles(1000.0, ubicacion).size());
    }
	
	
	@Test
	public void testEqualsObjetoTrue() {
		assertTrue(ecoCity.equals(ecoCity));
	}
	
	@Test
	public void testEqualsObjetoFalse() {
		Object otroObjeto = new String("Segovia");
		assertFalse(ecoCity.equals(otroObjeto));
	}
	
	@Test
	public void testEqualsIdTrue() {
		EcoRiderCity otraCiudad = new EcoRiderCity("Valladolid", 100, 20);
		assertTrue(ecoCity.equals(otraCiudad));
	}
	
	@Test
	public void testEqualsIdFalse() {
		EcoRiderCity otraCiudad = new EcoRiderCity("Segovia", 10, 20);
		assertFalse(ecoCity.equals(otraCiudad));
	}
	
	@Test
	public void testEqualsNull() {
		assertFalse(ecoCity.equals(null));
	}
	
	@Test
	public void testToString() {
		String texto = ecoCity.toString();
		assertTrue(texto.contains("EcoRiderCity"));
		assertTrue(texto.contains("Valladolid"));
		assertTrue(texto.contains(""+ecoCity.getNumeroTotalParkings()));
		assertTrue(texto.contains("10"));
	}
	
	@Test
    public void testCloneIdentidadYDatos() {
        // 1. Preparación
        EcoRiderCity original = new EcoRiderCity("Valencia", 50.0, 100.0);
        
        // 2. Clonación
        EcoRiderCity copia = original.clone();

        // 3. Verificaciones
        // Comprobamos que NO son el mismo objeto en memoria
        assertNotSame("El clon y el original deben ser objetos distintos", original, copia);
        
        // Comprobamos que tienen los mismos datos
        assertEquals("El ID debe ser idéntico", original.getId(), copia.getId());
        assertEquals("La fianza debe ser idéntica", original.getFianza(), copia.getFianza(), 0.001);
    }

    @Test
    public void testCloneIndependenciaDeListas() {
        EcoRiderCity original = new EcoRiderCity("Bilbao", 20.0, 100.0);
        GPS gps = new GPS(1, 1);
        EcoRiderParking p1 = new EcoRiderParking("P-Clone", "Bilbao", gps, 10, 0);
        original.agregarParking(p1);
        EcoRiderCity copia = original.clone();
        assertEquals(1, original.getNumeroTotalParkings());
        assertEquals(1, copia.getNumeroTotalParkings());
        copia.eliminarParking("P-Clone");
        assertEquals("La copia debería tener 0 parkings tras eliminar", 0, copia.getNumeroTotalParkings());
        assertEquals("El original debe conservar su parking", 1, original.getNumeroTotalParkings());
    }
	
	//METODOS AUXILIARES SOLO PARA LOS TESTER
	
	/**
     * Cambia algunas plazas a INOPERATIVAS (la primera mitad)
     */
    private void cambiarAlgunasPlazasAInoperativas(EcoRiderParking parking) {
        int totalPlazas = parking.getPlazas().size();
        for (int i = 0; i < totalPlazas / 2; i++) {
            parking.getPlazas().get(i).setInoperativa();
        }
    } 
}
