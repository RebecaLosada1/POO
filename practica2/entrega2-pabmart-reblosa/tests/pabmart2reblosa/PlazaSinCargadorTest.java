package pabmart2reblosa;
/**
 * @author pabmart2
 * @author reblosa
 */
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import pabmartreblosa.PlazaSinCargador;
import pabmartreblosa.Plaza;
import pabmartreblosa.GasolineVehicle;
import pabmartreblosa.ElectricCar;
import pabmartreblosa.Vehiculo;

public class PlazaSinCargadorTest {

    private PlazaSinCargador plaza;
    private GasolineVehicle cocheGasolina;
    private ElectricCar cocheElectrico;

    @Before
    public void setUp() {
        plaza = new PlazaSinCargador("P-SIN-01");
        cocheGasolina = new GasolineVehicle("G-01", "Ford", "Fiesta", "1234-GAS", 5.0, 5);
        cocheElectrico = new ElectricCar("E-01", "Tesla", "Model3", "0000-ELC", 15.0, 5, 50.0, 50.0);
    }

    @Test
    public void testConstructorValido() {
        assertEquals("P-SIN-01", plaza.getId());
        assertEquals(Plaza.EstadoPlaza.DISPONIBLE, plaza.getEstado());
    }
    
    @Test (expected = NullPointerException.class)
    public void testConstructorIdNula() {
    	 plaza = new PlazaSinCargador(null);
    }
    
    @Test
    public void testAparcarElectrico() {
    	assertFalse(plaza.aparcar(cocheElectrico));
    }
    
    @Test
    public void testAparcarOcupado() {
    	plaza.aparcar(cocheGasolina);
    	assertFalse(plaza.aparcar(cocheGasolina));
    }
    
    @Test
    public void testAparcarNulo() {
    	assertFalse(plaza.aparcar(null));
    }
    
    @Test
    public void testEsValidaParaGasolina() {
        assertTrue(plaza.esValidaPara(cocheGasolina));
    }

    @Test
    public void testEsValidaParaElectrico() {
        assertFalse(plaza.esValidaPara(cocheElectrico));
    }
    
    @Test
    public void testEsValidaParaNull() {
        assertFalse(plaza.esValidaPara(null));
    }

    @Test
    public void testCalcularCosteRecarga() {
        assertEquals(0.0, plaza.calcularCosteRecarga(cocheGasolina), 0.01);
    }
 
    @Test
    public void testCloneConCoche() {
        plaza.aparcar(cocheGasolina);
        PlazaSinCargador clon = plaza.clone();
        assertNotSame(plaza, clon);
        assertEquals(plaza.getId(), clon.getId());
        assertEquals(Plaza.EstadoPlaza.OCUPADA, clon.getEstado());
        Vehiculo cocheClon = clon.sacarVehiculo();
        assertNotNull(cocheClon);
        assertNotSame(cocheGasolina, cocheClon); 
        assertEquals(cocheGasolina.getId(), cocheClon.getId());
        assertEquals(Plaza.EstadoPlaza.DISPONIBLE, clon.getEstado());
    }

    @Test
    public void testEqualsNull() {
        assertFalse(plaza.equals(null));
    }

    @Test
    public void testEqualsDiferenteClase() {
        assertFalse(plaza.equals("PLaza"));
    }
    
    @Test
    public void testEqualsMismoObjeto() {
        assertTrue(plaza.equals(plaza));
    }
    
    @Test
    public void testClone() {
        plaza.aparcar(cocheGasolina);        
        PlazaSinCargador plazaClon = plaza.clone();        
        assertNotSame("El clon debe ser un objeto diferente", plaza, plazaClon);
        assertEquals("El clon debe ser igual en contenido (equals)", plaza, plazaClon);
        assertNotNull("El clon debería tener un vehículo aparcado", plazaClon.getVehiculo());
        assertNotSame("El vehículo dentro del clon debe ser una copia, no la misma referencia", 
        plaza.getVehiculo(), plazaClon.getVehiculo());
        assertEquals("El vehículo del clon debe ser igual en contenido", 
        plaza.getVehiculo(), plazaClon.getVehiculo());        
        assertEquals("El ID debe mantenerse", plaza.getId(), plazaClon.getId());
    }
    
    @Test
    public void testCloneVacia() {
        PlazaSinCargador plazaClon = plaza.clone();
        assertNotSame(plaza, plazaClon);
        assertEquals(plaza, plazaClon);
        assertNull(plazaClon.getVehiculo());
    }
    
    @Test
    public void testToString() {
        String texto = plaza.toString();
        assertTrue(texto.contains("PlazaSinCargador"));
        assertTrue(texto.contains("P-SIN-01"));
    }
    
    @Test
    public void testSetOperativa() {
    	plaza.setInoperativa();
    	assertTrue(plaza.setOperativa());
    	assertEquals(plaza.getEstado(), Plaza.EstadoPlaza.DISPONIBLE);
   
    }
    
    @Test
    public void testSetOperativaFalse() {
    	assertFalse(plaza.setOperativa());
    	assertEquals(plaza.getEstado(), Plaza.EstadoPlaza.DISPONIBLE);
    }
    
    @Test
    public void testReservarTrue() {
    	assertTrue(plaza.reservar());	
    }
    
    @Test
    public void testReservarFalse() {
    	plaza.setInoperativa();
    	assertFalse(plaza.reservar());	
    }
}