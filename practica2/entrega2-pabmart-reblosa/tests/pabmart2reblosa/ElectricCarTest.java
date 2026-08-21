package pabmart2reblosa;
/**
 * @author pabmart2
 * @author reblosa
 */
import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import pabmartreblosa.ElectricCar;
import pabmartreblosa.Cargador;

public class ElectricCarTest {

	private ElectricCar coche;
    private Cargador cargadorA;
    private Cargador cargadorC;
    
    @Before
    public void setUp() {
        coche = new ElectricCar("C-01", "Tesla", "Model 3", "1234-BCD", 5.0, 4, 50.0, 50.0);
        cargadorA = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 7.0, 0.50);
        cargadorC = new Cargador("C-02", Cargador.TipoCorriente.CONTINUA, 50.0, 0.80);
    }
    
    @Test
    public void testConstructorValido() {
    	assertEquals("C-01", coche.getId());
    	assertEquals(50.0, coche.getCapacidadBateria(), 0.01);
    }
    
    @Test (expected = NullPointerException.class)
    public void testConstructorIdNull() {
    	coche = new ElectricCar(null, "Tesla", "Model 3", "1234-BCD", 5.0, 4, 50.0, 50.0);
    }
    
    @Test (expected = NullPointerException.class)
    public void testConstructorMarcaNull() {
    	  coche = new ElectricCar("C-01", null, "Model 3", "1234-BCD", 5.0, 4, 50.0, 50.0);
    }
    
    @Test (expected = NullPointerException.class)
    public void testConstructorModeloNull() {
    	  coche = new ElectricCar("C-01", "Tesla", null, "1234-BCD", 5.0, 4, 50.0, 50.0);
    }
    
    @Test (expected = NullPointerException.class)
    public void testConstructorMatriculaNull() {
    	  coche = new ElectricCar("C-01", "Tesla", "Model 3", null, 5.0, 4, 50.0, 50.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorConsumoNegativo() {
    	 coche = new ElectricCar("C-01", "Tesla", "Model 3", "1234-BCD", -5.0, 4, 50.0, 50.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testCOnstructorOcupantesNegativos() {
    	coche = new ElectricCar("C-01", "Tesla", "Model 3", "1234-BCD", 5.0, -4, 50.0, 50.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testCOnstructorOcupantesFueraDeRango() {
    	coche = new ElectricCar("C-01", "Tesla", "Model 3", "1234-BCD", 5.0, 6, 50.0, 50.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorPorcentajeBateriaNegativo() {
    	coche = new ElectricCar("C-01", "Tesla", "Model 3", "1234-BCD", 5.0, 4, -50.0, 50.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorPorcentajeBateriaFueraDeRango() {
    	coche = new ElectricCar("C-01", "Tesla", "Model 3", "1234-BCD", 5.0, 4, 150.0, 50.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorCapacidadBateriaNegativa() {
    	coche = new ElectricCar("C-01", "Tesla", "Model 3", "1234-BCD", 5.0, 4, 50.0, -50.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorCapacidadBateriaFueraDeRangoPorDebajo() {
    	coche = new ElectricCar("C-01", "Tesla", "Model 3", "1234-BCD", 5.0, 4, 50.0, 20.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorCapacidadBateriaFueraDeRangoPorArriba() {
    	coche = new ElectricCar("C-01", "Tesla", "Model 3", "1234-BCD", 5.0, 4, 50.0, 70.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testSetPorcentajeBateriaExcesiva() {
    	coche.setPorcentajeBateria(120);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testSetPorcentajeBateriaNegativa() {
    	coche.setPorcentajeBateria(-120);
    }
    
    @Test
    public void testGetFianzaAPagar() {
    	double fianzaOriginal = 100.0;
        assertEquals(120.0, coche.getFianzaAPagar(fianzaOriginal), 0.01);
    }
    
    @Test
    public void testGetFianzaAPagarUnOcupante() {
    	coche = new ElectricCar("C-01", "Tesla", "Model 3", "1234-BCD", 5.0, 1, 50.0, 50.0);
        assertEquals(105.0, coche.getFianzaAPagar(100.0), 0.01);
    }
    
    @Test
    public void testGetPagoAlquiler() {
        coche.setTarifaCargadorActual(2.0);
        assertEquals(70.0, coche.getPagoAlquiler(20.0), 0.01);
    }
    
    @Test
    public void testCompatibilidadAlterna() {
        assertTrue(coche.esCompatibleConCargador(cargadorA));
    }

    @Test
    public void testCompatibilidadContinua() {
        assertTrue(coche.esCompatibleConCargador(cargadorC));
    }

    @Test
    public void testCompatibilidadNulo() {
        assertFalse(coche.esCompatibleConCargador(null));
    }
    
    @Test
    public void realizarViajeBateriaCero() {
    	coche.setPorcentajeBateria(0);
    	coche.realizarViaje(100);
    }
    
    @Test
    public void testClone() {
        coche.realizarViaje(100.0); 
        ElectricCar clon = coche.clone();
        assertNotSame(coche, clon);
        assertEquals(coche.getId(), clon.getId());
        assertEquals(coche.getKmAlquiler(), clon.getKmAlquiler(), 0.01);
        assertEquals(coche.getCapacidadBateria(), clon.getCapacidadBateria(), 0.01);
    }
    
    @Test
    public void testToString() {
        String texto = coche.toString();
        assertTrue(texto.contains("ElectricCar"));
        assertTrue(texto.contains("50.0kW"));
        assertTrue(texto.contains("50.0%"));
    }
    
    @Test
    public void testEqualsMismoObjeto() {
        assertTrue(coche.equals(coche));
    }

    @Test
    public void testEqualsMismoId() {
        ElectricCar otroCoche = new ElectricCar("C-01", "Rimac", "Nevera", "1234-PDF", 6.0, 5, 100.0, 60.0);
        assertTrue(coche.equals(otroCoche));
    }

    @Test
    public void testEqualsDiferenteId() {
        ElectricCar cocheDistinto = new ElectricCar("C-99", "Tesla", "Model 3", "1234-PDF", 5.0, 4, 50.0, 50.0);
        assertFalse(coche.equals(cocheDistinto));
    }

    @Test
    public void testEqualsNull() {
        assertFalse(coche.equals(null));
    }

    @Test
    public void testEqualsDiferenteClase() {
        String NoEsCoche = "coche";
        assertFalse(coche.equals(NoEsCoche));
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
}
