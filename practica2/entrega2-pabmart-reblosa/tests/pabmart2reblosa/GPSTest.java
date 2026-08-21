package pabmart2reblosa;

/**
 * @author pabmart2
 * @author reblosa
 */
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import pabmartreblosa.GPS;

public class GPSTest {
	private GPS gps;
	
	@Before
	public void setUp() {
		gps = new GPS(30, 20, 10, 'S', 10, 20, 30, 'E');
	}
	
	@Test 	
	public void testConstructorGDConArgumentosValidos() {
		GPS gps = new GPS(25.0, 50);
		assertEquals(25, gps.getLatitudGD(), 0.0001);
		assertEquals(50, gps.getLongitudGD(), 0.0001);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorDGConLatitudInvalida() {
		GPS gps = new GPS(-120, 10);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorDGConLongitudInvalida() {
		GPS gps = new GPS(25, 230);
	}
	
	@Test
	public void testConstructorGPSconParametrosNulos() {
		GPS gps = new GPS();
	}
	
	@Test 
	public void testConstructorGMSConArgumentosValidos() {
		assertEquals(30, gps.getGradosLatitud());
		assertEquals(20, gps.getMinutosLatitud());
		assertEquals(10, gps.getSegundosLatitud(), 0.1);
		assertEquals('S', gps.getHemisferioLatitud());
		assertEquals(10, gps.getGradosLongitud());
		assertEquals(20, gps.getMinutosLongitud());
		assertEquals(30, gps.getSegundosLongitud(), 0.1);
		assertEquals('E', gps.getHemisferioLongitud());
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorGMDConGradosLatitudInvalidos() {
		GPS gps = new GPS(-30, 20, 10, 'S', 10, 20, 30, 'E');
	}
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorGMDConMinutosLatitudInvalidos() {
		GPS gps = new GPS(30, -20, 10, 'S', 10, 20, 30, 'E');
	}
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorGMDConSegundosLatitudInvalidos() {
		GPS gps = new GPS(30, 20, -10, 'S', 10, 20, 30, 'E');
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorGMDConHemisferioLatitudInvalido() {
		GPS gps = new GPS(30, 20, 10, 'X', 10, 20, 30, 'E');
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorGMDConGradosLongitudInvalidoss() {
		GPS gps = new GPS(30, 20, 10, 'S', -10, 20, 30, 'E');
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorGMDConMinutosLongitudInvalidos() {
		GPS gps = new GPS(30, 20, 10, 'S', 10, -20, 30, 'E');
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorGMDConSegundosLongitudInvalidos() {
		GPS gps = new GPS(30, 20, 10, 'S', 10, 20, -30, 'E');
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorGMDConHemisferioLongitudInvalido() {
		GPS gps = new GPS(30, 20, 10, 'S', 10, 20, 30, 'X');
	}
	
	@Test
	public void testConvertirGMSaGDConParametrosValidos() {
		assertEquals(10.34, gps.getLongitudGD(), 0.01);
		assertEquals(-30.33, gps.getLatitudGD(), 0.01);
	}
	
	@Test
	public void testConvertirGMSaGDConParametrosNulos() {
		GPS gps = new GPS();
		assertEquals(0.0, gps.getLongitudGD(), 0.01);
		assertEquals(0.0, gps.getLatitudGD(), 0.01);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConvertirGMSaGDParametrosInvalidos() {
		GPS gps = new GPS(130, 20, 10, 'S', 10, 20, 30, 'E'); 
	}
	
	@Test 
	public void testGetterLatitudGD() {
		GPS gps = new GPS(-30.33, 30.34);
		assertEquals(-30.33, gps.getLatitudGD(), 0.01);
	}
	
	@Test 
	public void testGetterLongitudGD() {
		GPS gps = new GPS(-30.33, 30.34);
		assertEquals(30.34, gps.getLongitudGD(), 0.01);
	}
	
	@Test
	public void testGetterGradosLatitudGMS() {
		assertEquals(30, gps.getGradosLatitud());
	}
	
	@Test
	public void testGetterMinutosLatitudGMS() {
		assertEquals(20, gps.getMinutosLatitud());
	}
	
	@Test
	public void testGetterSegundosLatitudGMS() {
		assertEquals(10, gps.getSegundosLatitud(), 0.01);
	}
	
	@Test
	public void testGetterHemisferioLatitudGMS() {
		assertEquals('S', gps.getHemisferioLatitud());
	}
	
	@Test
	public void testGetterHemisferioNorte() {
		GPS gpsNorte = new GPS(30, 10);
		assertEquals('N', gpsNorte.getHemisferioLatitud());
	}
	
	@Test
	public void testGetterGradosLongitudGMS() {
		assertEquals(10, gps.getGradosLongitud());
	}
	
	@Test
	public void testGetterMinutosLongitudGMS() {
		assertEquals(20, gps.getMinutosLongitud());
	}
	
	@Test
	public void testGetterSegundosLongitudGMS() {
		assertEquals(30, gps.getSegundosLongitud(), 0.01);
	}
	
	@Test
	public void testGetterHemisferioLongitudGMS() {
		assertEquals('E', gps.getHemisferioLongitud());
	}
	
	@Test
	public void testGetterHemisferioOeste() {
		GPS gpsOeste = new GPS(30, -10);
		assertEquals('O', gpsOeste.getHemisferioLongitud());
	}
	 
	@Test
	public void testGetLatitudGMS() {
		String latitudString = gps.getLatitudGMS();
		assertTrue(latitudString.contains("30º"));
		assertTrue(latitudString.contains("20'"));
		assertTrue(latitudString.contains("10.0''"));
		assertTrue(latitudString.contains("S"));
	}
	
	@Test
	public void testGetLongitudGMS() {
		String longitudString = gps.getLongitudGMS();
		assertTrue(longitudString.contains("10º"));
		assertTrue(longitudString.contains("20'"));
		assertTrue(longitudString.contains("30.0''"));
		assertTrue(longitudString.contains("E"));
	}
	
	@Test
    public void testDistanciaAMetros() {
        GPS coord1 = new GPS(40.4168, -3.7038);
        GPS coord2 = new GPS(41.3851, 2.1734);
        double distancia = coord1.distanciaA(coord2);
        assertTrue(distancia > 0);
        assertTrue(distancia > 490000 && distancia < 510000); //Aproximacion
    }
	
	@Test
    public void testDistanciaAKilometros() {
        GPS coord1 = new GPS(40.4168, -3.7038);
        GPS coord2 = new GPS(41.3851, 2.1734);
        double distanciaKm = coord1.distanciaAKilometros(coord2);
        assertTrue(distanciaKm > 490 && distanciaKm < 510); //Aproximacion
    }
	
	@Test
    public void testDistanciaCero() {
        GPS coord1 = new GPS(40.4168, -3.7038);
        GPS coord2 = new GPS(40.4168, -3.7038);
        double distancia = coord1.distanciaA(coord2);
        assertEquals(0.0, distancia, 0.001);
    }
	
	@Test
	public void testEqualsObejtoTrue() {
		assertTrue(gps.equals(gps));
	}
	
	@Test 
	public void testEqualsObjetoFalse() {
		Object otroObjeto = new String("Segovia");
		assertFalse(gps.equals(otroObjeto));
	}
	
	@Test 
	public void testEqualsValoresTrue() {
		GPS coord1 = new GPS(40.4168, -3.7038);
        GPS coord2 = new GPS(40.4168, -3.7038);
        assertTrue(coord1.equals(coord2));
	} 
	
	@Test
	public void testEqualsValoFalse() {
		GPS gps2 = new GPS(40, 20, 10, 'S', 10, 20, 30, 'E');
		assertFalse(gps.equals(gps2));
	}
	
	@Test
	public void testEqualsLatitudFalse() {
		GPS coord1 = new GPS(30.4168, -3.7038);
        GPS coord2 = new GPS(40.4168, -3.7038);
        assertFalse(coord1.equals(coord2)); 
	}
	
	@Test
	public void testEqualsLongitudFalse() {
		GPS coord1 = new GPS(40.4168, -3.7038);
        GPS coord2 = new GPS(40.4168, -6.7038);
        assertFalse(coord1.equals(coord2)); 
	} 
	
	@Test
	public void testEqualsNull() {
		assertFalse(gps.equals(null));
	}
	
	@Test
    public void testToString() {
        GPS gps = new GPS(40.5, -3.5);
        String texto = gps.toString();
        assertTrue(texto.contains("40.5"));
        assertTrue(texto.contains("-3.5")); 
        assertTrue(texto.contains("N"));    
        assertTrue(texto.contains("O"));   
        assertTrue(texto.contains("GPS"));  
    }

    @Test
    public void testClone() {
        GPS original = new GPS(10.0, 20.0);
        GPS copia = original.clone();
        assertNotSame("La copia y el original deben ser objetos distintos", original, copia);
        assertEquals("El contenido debe ser idéntico", original, copia);
        assertEquals(original.getLatitudGD(), copia.getLatitudGD(), 0.001);
        assertEquals(original.getLongitudGD(), copia.getLongitudGD(), 0.001);
    }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
