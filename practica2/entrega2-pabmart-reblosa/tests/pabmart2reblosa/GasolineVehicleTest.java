package pabmart2reblosa;
/**
 * @author pabmart2
 * @author reblosa
 */
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import pabmartreblosa.GasolineVehicle;
import pabmartreblosa.Cargador;

public class GasolineVehicleTest {

    private GasolineVehicle coche;
    private Cargador cargador;

    @Before
    public void setUp() {
        coche = new GasolineVehicle("G-01", "Ford", "Focus", "1234-LSD", 5.0, 5);
        cargador = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 7.0, 0.50);
    }
    
    @Test
    public void testConstructorValido() {
        assertEquals("G-01", coche.getId());
        assertEquals(5, coche.getNumOcupantes());
    }
    
    @Test
    public void testConstructorSegundaMano() {
        GasolineVehicle cocheSegundaMano = new GasolineVehicle("G-02", "Seat", "Ibiza", "9876-CBC", 6.0, 5, 50000.0);
        assertEquals(50000.0, cocheSegundaMano.getKmRecorridos(), 0.01);
        assertEquals("G-02", cocheSegundaMano.getId());
        assertEquals(0.0, cocheSegundaMano.getPagoAlquiler(0.0) / 1.5, 0.01); 
        assertEquals(750.0, cocheSegundaMano.getAutonomia(), 0.01);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorSegundaManoKilometrosNegativos() {
    	GasolineVehicle cocheSegundaMano = new GasolineVehicle("G-02", "Seat", "Ibiza", "9876-CBC", 6.0, 5, -100.0);
    }
    
    @Test (expected = NullPointerException.class)
    public void testCOnstructorIdNula() {
    	 coche = new GasolineVehicle(null, "Ford", "Focus", "1234-LSD", 5.0, 5);
    }
    
    @Test (expected = NullPointerException.class)
    public void testCOnstructorMarcaNula() {
    	 coche = new GasolineVehicle("G-01", null, "Focus", "1234-LSD", 5.0, 5);
    }
    
    @Test (expected = NullPointerException.class)
    public void testCOnstructorModeloNula() {
    	 coche = new GasolineVehicle("G-01", "Ford", null, "1234-LSD", 5.0, 5);
    }
    
    @Test (expected = NullPointerException.class)
    public void testCOnstructorMatriculaNula() {
    	 coche = new GasolineVehicle("G-01", "Ford", "Focus", null, 5.0, 5);
    }  
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorConsumoMedioNegativo() {
    	coche = new GasolineVehicle("G-01", "Ford", "Focus", "1234-LSD", -1, 5);
    }

    @Test (expected = IllegalArgumentException.class)
    public void testConstructorOcupantesNegativos() {
    	coche = new GasolineVehicle("G-01", "Ford", "Focus", "1234-LSD", 5.0, -1);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorOcupantesFueraDeRangoPorAbajo() {
    	coche = new GasolineVehicle("G-01", "Ford", "Focus", "1234-LSD", 5.0, 0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorOcupantesFueraDeRangoPorArriba() {
    	coche = new GasolineVehicle("G-01", "Ford", "Focus", "1234-LSD", 5.0, 6);
    }

    @Test
    public void testAutonomiaInicial() {
        assertEquals(900.0, coche.getAutonomia(), 0.01);
    }

    @Test
    public void testRealizarViajeConsumeGasolina() {
        coche.realizarViaje(100.0);
        assertEquals(100.0, coche.getKmRecorridos(), 0.01);
        assertEquals(800.0, coche.getAutonomia(), 0.01);
    }
    
    @Test
    public void testRealizarViajeVaciaDeposito() {
        coche.realizarViaje(1000.0);        
        assertEquals(0.0, coche.getAutonomia(), 0.01);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testRealizarViajeKilometrosNegativos() {
    	coche.realizarViaje(-1);
    }


    @Test
    public void testRecargar() {
        coche.realizarViaje(500.0); 
        assertNotEquals(900.0, coche.getAutonomia());        
        coche.recargar();        
        assertEquals(900.0, coche.getAutonomia(), 0.01);
    } 

    @Test
    public void testGetPagoAlquiler() {  
        coche.realizarViaje(100.0);
        assertEquals(27.5, coche.getPagoAlquiler(20.0), 0.01);
    }
    
    @Test
    public void testGetFianzaAPagar() {        
        assertEquals(125.0, coche.getFianzaAPagar(100.0), 0.01);
    }

    @Test
    public void testEsCompatibleConCargador() {
        assertFalse(coche.esCompatibleConCargador(cargador));
        assertFalse(coche.esCompatibleConCargador(null));
    }
    
    @Test
    public void testSetAutonomiaConsumoCero() {
    	coche = new GasolineVehicle("G-01", "Ford", "Focus", "1234-LSD", 0, 5);
    }

    @Test
    public void testClone() {
        coche.realizarViaje(100.0);
        GasolineVehicle clon = coche.clone();        
        assertNotSame(coche, clon);
        assertEquals(coche.getId(), clon.getId());
        assertEquals(coche.getAutonomia(), clon.getAutonomia(), 0.01);
        assertEquals(coche.getPagoAlquiler(10), clon.getPagoAlquiler(10), 0.01);
    }

    @Test
    public void testEquals() {
        GasolineVehicle otro = new GasolineVehicle("G-01", "Audi", "A4", "0000", 6.0, 2);
        assertTrue(coche.equals(otro));        
        GasolineVehicle distinto = new GasolineVehicle("G-99", "Ford", "Focus", "1234", 5.0, 5);
        assertFalse(coche.equals(distinto));
    }
    
    @Test
    public void testEqualsMismoObjeto() {
        assertTrue(coche.equals(coche));
    }

    @Test
    public void testEqualsNull() {
        assertFalse(coche.equals(null));
    }

    @Test
    public void testEqualsOtraClase() {
        String noEsCoche = "Hola";
        assertFalse(coche.equals(noEsCoche));
    }
    
    @Test
    public void testToString() {
        String texto = coche.toString();
        assertTrue(texto.contains("G-01"));
        assertTrue(texto.contains("Ford"));
        assertTrue(texto.contains("Focus"));
        assertTrue(texto.contains("1234-LSD"));
        assertTrue(texto.contains("5"));
        assertTrue(texto.contains("0"));
    }
}