package pabmart2reblosa;
/**
 * @author pabmart2
 * @author reblosa
 */

import static org.junit.Assert.*;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import fabricante.externo.tarjetas.TarjetaMonedero;
import pabmartreblosa.Cargador;
import pabmartreblosa.EcoRiderCity;
import pabmartreblosa.EcoRiderParking;
import pabmartreblosa.GPS;
import pabmartreblosa.Plaza;
import pabmartreblosa.Plaza.EstadoPlaza;
import pabmartreblosa.GasolineVehicle;
import pabmartreblosa.ElectricCar;
import pabmartreblosa.PlazaSinCargador;
import pabmartreblosa.PlazaConCargador;


public class EcoRiderParkingTest {
	private GPS gps;
	private EcoRiderParking ecoParking;
	private EcoRiderCity ecoCity;
	private List<Plaza> plazas;
	private TarjetaMonedero tarjeta;
	private GasolineVehicle coche;
	private Plaza plaza;
	private Cargador cargador;
	
	@Before
	public void setUpGPS() {
		gps = new GPS(46.3, -45.5);
		ecoParking = new EcoRiderParking("P1", "Centro", gps, 10, 20);
		plazas = ecoParking.getPlazas();
		ecoCity = new EcoRiderCity("Valladolid", 10, 100);
		tarjeta = new TarjetaMonedero("A156Bv09_1zXo894", 100);
		ecoParking.setEcoCity(ecoCity);
		cargador = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 7.0, 0.5);
		plaza = new PlazaConCargador("P-100", cargador);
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
	public void testSetNombreArgumentoValido() {
		ecoParking.setNombre("Madrid");
		assertEquals("Madrid", ecoParking.getNombre());
	}
	
	@Test (expected = NullPointerException.class)
	public void testSetNombreArgumentoNulo() {
		ecoParking.setNombre(null);
	}
	
	@Test (expected = NullPointerException.class) 
	public void testSetEcoCityNulo() {
		ecoParking.setEcoCity(null);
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
    public void testSetTasaAlquiler() {
        assertEquals("La tasa inicial debe ser 10.0", 10.0, ecoParking.getTasaAlquiler(), 0.001);        
        ecoParking.setTasaAlquiler(15.50);
        assertEquals("La tasa debe haberse actualizado a 15.50", 15.50, ecoParking.getTasaAlquiler(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetTasaAlquilerNegativa() {
        ecoParking.setTasaAlquiler(-5.0);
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
		ReservarTodasLasPlazas(ecoParking);
		assertEquals(0, ecoParking.getPlazasDisponibles());
	}
	
	@Test
    public void testGetPlazasOcupadas() {
		GasolineVehicle coche = new GasolineVehicle("V-TEST", "Ford", "Fiesta", "1234-GGG", 5.0, 4);
        assertTrue(ecoParking.devolverVehiculo("P1-P1", tarjeta, coche, 50.0));
        assertEquals(1, ecoParking.getPlazasOcupadas());    
    }
	
	@Test
	public void testGetPlazasInoperativas() {
		assertEquals(0, ecoParking.getPlazasInoperativas());
		cambiarAlgunasPlazasAInoperativas(ecoParking);
		assertEquals(5, ecoParking.getPlazasInoperativas());
	}
	
	@Test
	public void testGetPrecio() {
		ecoParking.setTasaAlquiler(30.0);
		assertEquals(30.0, ecoParking.getTasaAlquiler(), 0.01);
	}
	
	@Test
	public void testTienePlazasDisponiblesTrue() {
		assertTrue(ecoParking.tienePlazasDisponibles());
	} 
	
	@Test
	public void testTienePlazasDisponiblesFalse() {
		ReservarTodasLasPlazas(ecoParking);
		assertFalse(ecoParking.tienePlazasDisponibles());
	}
	
	@Test
	public void testEstaCompletoTrue() {
		ReservarTodasLasPlazas(ecoParking);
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
            plaza.setInoperativa();
        }
		assertFalse(ecoParking.esOperativo());
	}
	
	@Test
    public void testAlquilarVehiculoPlazaVacia() {
        assertFalse(ecoParking.alquilarVehiculo("P1-P5", tarjeta));
    }
	
	@Test
    public void testAlquilarVehiculoTrue() {
        GasolineVehicle coche = new GasolineVehicle("V-01", "Ford", "Fiesta", "1111-AAA", 5.0, 4);
        ecoParking.devolverVehiculo("P1-P1", tarjeta, coche, 0.0);
        assertTrue(ecoParking.alquilarVehiculo("P1-P1", tarjeta));
        assertEquals(EstadoPlaza.DISPONIBLE, ecoParking.getEstadoPlaza("P1-P1"));
    }
	
	@Test 
	public void testAlquilarVehiculoNoHayPlazas() {
		assertFalse(ecoParking.alquilarVehiculo("P1-P1", tarjeta));
	}
	
	@Test
    public void testDevolverVehiculoIdNoExiste() {
        GasolineVehicle coche = new GasolineVehicle("V-01", "Ford", "Fiesta", "0000-FFF", 5.0, 4);
        tarjeta = new TarjetaMonedero("A156Bv09_1zXo894", 1);
        assertFalse(ecoParking.devolverVehiculo("P-INVENTADA", tarjeta, coche, 10.0));
    }
	
	@Test (expected = NullPointerException.class)
	public void testAlquilarIdNulo() {
		ecoParking.alquilarVehiculo(null, tarjeta);
	}
	
	@Test
    public void testAlquilarVehiculoSaldoInsuficiente() {       
        tarjeta = new TarjetaMonedero("A156Bv09_1zXo894", 1);
        assertFalse(ecoParking.alquilarVehiculo("P1-P1", tarjeta));
    }
	
	@Test
    public void testDevolverVehiculoTrue() {
        GasolineVehicle coche = new GasolineVehicle("V-TEST", "Ford", "Fiesta", "1234-GGG", 5.0, 4);
        assertTrue(ecoParking.devolverVehiculo("P1-P1", tarjeta, coche, 50.0));
    }

    @Test(expected = NullPointerException.class)
    public void testDevolverVehiculoIdNulo() {
        GasolineVehicle coche = new GasolineVehicle("V-TEST", "Ford", "Fiesta", "1234-GGG", 5.0, 4);
        ecoParking.devolverVehiculo(null, tarjeta, coche, 10.0);
    }
    
    @Test(expected = NullPointerException.class)
    public void testDevolverVehiculoVehiculoNulo() {
        GasolineVehicle coche = new GasolineVehicle("V-TEST", "Ford", "Fiesta", "1234-GGG", 5.0, 4);
        ecoParking.devolverVehiculo("P1-P1", tarjeta, null, 10.0);
    }
    
    
    @Test(expected = IllegalArgumentException.class)
    public void testDevolverVehiculoKilometrosNegativos() {
        GasolineVehicle coche = new GasolineVehicle("V-TEST", "Ford", "Fiesta", "1234-GGG", 5.0, 4);
        ecoParking.devolverVehiculo("P1-P1", tarjeta, coche, -1);
    }
    
    @Test 
    public void testDevolverVehiculoPlazaOcupada() {
        ecoParking.reservarPlaza("P1-P1"); 
        GasolineVehicle coche2 = new GasolineVehicle("V-TEST2", "Seat", "Ibiza", "5678-HHH", 5.0, 4);     
        boolean resultado = ecoParking.devolverVehiculo("P1-P1", tarjeta, coche2, 20.0);       
        assertFalse("No se puede devolver un vehículo en una plaza que no está DISPONIBLE", resultado);
    }
	
    @Test
    public void testDevolverVehiculoElectricoEnPlazaSinCargador() {
        String idPlazaSinCargador = "P1-P1"; 
        ElectricCar cocheElectrico = new ElectricCar("V-ELEC", "Tesla", "Y", "0000-EEE", 5.0, 4, 50.0, 50.0);
        assertFalse(ecoParking.devolverVehiculo(idPlazaSinCargador, tarjeta, cocheElectrico, 10.0));
    }

    @Test
    public void testDevolverVehiculoElectricoEnPlazaConCargador() {
        
        ElectricCar cocheElectrico = new ElectricCar("V-ELEC", "Tesla", "Y", "0000-EEE", 5.0, 4, 50.0, 50.0);
        assertTrue(ecoParking.devolverVehiculo("P-100", tarjeta, cocheElectrico, 10.0));
    }
    
    @Test
    public void testDevolverVehiculoSaldoInsuficiente() {
    	tarjeta = new TarjetaMonedero("A156Bv09_1zXo894", 1);
        GasolineVehicle coche = new GasolineVehicle("V-POBRE", "Ford", "Fiesta", "1234-GGG", 5.0, 4);
        ecoParking.setTasaAlquiler(1000.0); 
        assertFalse(ecoParking.devolverVehiculo("P1-P1", tarjeta, coche, 50.0));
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
	public void testReservarPlazaNula() {
		assertFalse(ecoParking.reservarPlaza(null));
	}
	
	@Test
    public void testReservarPlazaYaReservada() {
        ecoParking.reservarPlaza("P1-P1");
        assertFalse(ecoParking.reservarPlaza("P1-P1"));
    }
	
	@Test 
	public void testGetEstadoPlazaValido() { 
		assertEquals(EstadoPlaza.DISPONIBLE, ecoParking.getEstadoPlaza("P1-P1"));
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testGetEstadoPlazaNoValido() {
		assertEquals(EstadoPlaza.DISPONIBLE, ecoParking.getEstadoPlaza("Camion"));
	}
	 
	@Test (expected = NullPointerException.class)
	public void testGetEstadoPlazaNulo() {
		assertEquals(EstadoPlaza.DISPONIBLE, ecoParking.getEstadoPlaza(null)); 
	}
	
	@Test
	public void testAmpliarParking() {
		ecoParking.ampliarParking();
		assertEquals(30, ecoParking.getNumeroPlazas());
	}
	
	
	@Test
	public void testEqualsObjetoTrue() {
		assertTrue(ecoParking.equals(ecoParking));
	}
	
	@Test
	public void testEqualsObjetoFalse() {
		Object otroObjeto = new String("Segovia");
		assertFalse(ecoParking.equals(otroObjeto));
	}
	
	@Test
	public void testEqualsIdTrue() {
		EcoRiderParking parking = new EcoRiderParking("P1", "Oeste", gps, 10, 20);
		assertTrue(ecoParking.equals(parking));
	}
	
	@Test
	public void testEqualsIdFalse() {
		EcoRiderParking parking = new EcoRiderParking("P2", "Oeste", gps, 10, 20);
		assertFalse(ecoParking.equals(parking));
	}
	
	@Test
	public void testEqualsNullFalse() {
		assertFalse(ecoParking.equals(null));
	}
	
	@Test
	public void testToStrings() {
		EcoRiderParking parking = new EcoRiderParking("P2", "Oeste", gps, 10, 20);
		String texto = parking.toString();
		assertTrue(texto.contains("Parking"));
		assertTrue(texto.contains("P2"));
		assertTrue(texto.contains("Oeste"));
		assertTrue(texto.contains("10"));
		assertTrue(texto.contains("libres"));
	}
	
	@Test
    public void testCloneValoresEIndependencia() {
        EcoRiderParking clon = ecoParking.clone();
        assertNotSame(ecoParking, clon);
        assertEquals(ecoParking.getId(), clon.getId());
        assertEquals(ecoParking.getNombre(), clon.getNombre());
        assertEquals(ecoParking.getTamBloque(), clon.getTamBloque());
        assertEquals(ecoParking.getTasaAlquiler(), clon.getTasaAlquiler(), 0.001);
        assertEquals(ecoParking.getUbicacion().getLatitudGD(), clon.getUbicacion().getLatitudGD(), 0.001);
        assertNotSame(ecoParking.getUbicacion(), clon.getUbicacion());
        GPS nuevaUbicacionClon = new GPS(0.0, 0.0);
        clon.setUbicacion(nuevaUbicacionClon);
        assertNotEquals(ecoParking.getUbicacion().getLatitudGD(), clon.getUbicacion().getLatitudGD(), 0.001);
    }
	
	//METODOS AUXILIARES PARA LOS TESTER

	/** 
     * Cambia todas las plazas de un parking a OCUPADAS
     */
	private void ReservarTodasLasPlazas(EcoRiderParking parking) {
        for (Plaza plaza : parking.getPlazas()) {
            plaza.reservar();
        }
    }
	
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
