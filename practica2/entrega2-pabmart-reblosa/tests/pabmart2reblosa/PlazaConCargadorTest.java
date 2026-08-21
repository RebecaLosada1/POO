package pabmart2reblosa;
/**
 * @author pabmart2
 * @author reblosa
 */
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import pabmartreblosa.PlazaConCargador;
import pabmartreblosa.Plaza;
import pabmartreblosa.Cargador;
import pabmartreblosa.Vehiculo;
import pabmartreblosa.ElectricCar;
import pabmartreblosa.GasolineVehicle;

public class PlazaConCargadorTest {

    private PlazaConCargador plaza;
    private Cargador cargador;
    private ElectricCar cocheElectrico;
    private GasolineVehicle cocheGasolina;

    @Before
    public void setUp() {
        cargador = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 7.0, 0.50);
        plaza = new PlazaConCargador("P-100", cargador);
        cocheElectrico = new ElectricCar("E-01", "Tesla", "Model 3", "0000-ELC", 5.0, 5, 50.0, 50.0);
        cocheGasolina = new GasolineVehicle("G-01", "Ford", "Fiesta", "1234-GAS", 5.0, 5);
    }

    @Test
    public void testConstructorValido() {
        assertEquals("P-100", plaza.getId());
        assertEquals(cargador, plaza.getCargador());
        assertEquals(Plaza.EstadoPlaza.DISPONIBLE, plaza.getEstado());
    }

    @Test(expected = NullPointerException.class)
    public void testConstructorCargadorNulo() {
        new PlazaConCargador("P-200", null);
    }

    @Test
    public void testEsValidaParaElectricCar() {
        assertTrue(plaza.esValidaPara(cocheElectrico));
    }

    @Test
    public void testEsValidaParaGasolineVehicle() {
        assertFalse(plaza.esValidaPara(cocheGasolina));
    }

    @Test
    public void testEsValidaParaNull() {
        assertFalse(plaza.esValidaPara(null));
    }


    @Test
    public void testSacarVehiculo() {
        assertTrue(plaza.aparcar(cocheElectrico));
        assertEquals(Plaza.EstadoPlaza.OCUPADA, plaza.getEstado());
    }
    
    @Test
    public void testsacarVehiculoFalla() {
    	assertEquals(Plaza.EstadoPlaza.DISPONIBLE, plaza.getEstado());
    	plaza.aparcar(null);
        assertNull(plaza.sacarVehiculo());
    }
    
    @Test
    public void testCalcularCosteRecargaElectrico() {
        double coste = plaza.calcularCosteRecarga(cocheElectrico);
        assertEquals(12.5, coste, 0.01);
    }

    @Test
    public void testCalcularCosteRecargaGasolina() {
        double coste = plaza.calcularCosteRecarga(cocheGasolina);
        assertEquals(0.0, coste, 0.01);
    }

    @Test
    public void testCalcularCosteRecargaNull() {
        assertEquals(0.0, plaza.calcularCosteRecarga(null), 0.01);
    }

    @Test
    public void testClone() {
        plaza.aparcar(cocheElectrico);        
        PlazaConCargador clon = plaza.clone();      
        assertNotSame(plaza, clon);	
        assertEquals(plaza.getId(), clon.getId());        
        assertNotSame(plaza.getCargador(), clon.getCargador());
        assertEquals(plaza.getCargador().getId(), clon.getCargador().getId());       
        Vehiculo cocheClonado = clon.sacarVehiculo();
        assertNotNull(cocheClonado);
        assertNotSame(cocheElectrico, cocheClonado);
        assertEquals(cocheElectrico.getId(), cocheClonado.getId());
    }
	

    @Test
    public void testToString() {
        String texto = plaza.toString();
        assertTrue(texto.contains("PlazaConCargador"));
        assertTrue(texto.contains("P-100"));
        assertTrue(texto.contains("C-01")); 
    }
    
    @Test
    public void testEqualsMismoObjeto() {
        assertTrue(plaza.equals(plaza));
    }

    @Test
    public void testEqualsNull() {
        assertFalse(plaza.equals(null));
    }

    @Test
    public void testEqualsDiferenteClase() {
        assertFalse(plaza.equals("Hola"));
    }

    @Test
    public void testEqualsMismoIdMismoCargador() {
        Cargador cargador2 = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 7.0, 0.50);
        PlazaConCargador plaza2 = new PlazaConCargador("P-100", cargador2);
        assertTrue(plaza.equals(plaza2));
    }
    
    

    @Test
    public void testEqualsDiferenteId() {
        PlazaConCargador plaza2 = new PlazaConCargador("P-999", cargador);
        assertFalse(plaza.equals(plaza2));
    }

    @Test
    public void testEqualsMismoIdDiferenteCargador() {
        Cargador cargadorDistinto = new Cargador("C-67", Cargador.TipoCorriente.CONTINUA, 50.0, 0.80);
        PlazaConCargador plaza2 = new PlazaConCargador("P-100", cargadorDistinto);
        
        assertFalse(plaza.equals(plaza2));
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
 
        