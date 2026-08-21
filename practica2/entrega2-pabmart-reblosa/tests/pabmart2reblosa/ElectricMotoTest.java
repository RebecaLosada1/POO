package pabmart2reblosa;
/**
 * @author pabmart2
 * @author reblosa
 */
import static org.junit.Assert.*;

import org.junit.Test;
import org.junit.Before;
import pabmartreblosa.ElectricMoto;
import pabmartreblosa.Cargador;

public class ElectricMotoTest {

	private ElectricMoto moto;
    private Cargador cargadorAlterna;
    private Cargador cargadorContinua;
    
    @Before
    public void setUp() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", "1234-CSP", 5.0, 2, 50.0, 10.0);
    	cargadorAlterna = new Cargador("C-AC", Cargador.TipoCorriente.ALTERNA, 7.0, 0.50);
        cargadorContinua = new Cargador("C-DC", Cargador.TipoCorriente.CONTINUA, 50.0, 0.80);
        
    }
    
    @Test
    public void testConstructorIdValido() {
    	assertEquals("M-01", moto.getId()); 
    }
    
    @Test
    public void testConstructorSegundaManoValido() {
        ElectricMoto motoSegundaMano = new ElectricMoto("M-06", "Honda", "TBX", "1256-PPP", 5.0, 2, 5000.0, 50.0, 10.0);
        assertEquals(5000.0, motoSegundaMano.getKmRecorridos(), 0.01);
        assertEquals("M-06", motoSegundaMano.getId());
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorSegundaManoPOrcentajeBateriaFueraDeRangoPorAbajo() { 
        new ElectricMoto("M-06", "Honda", "TBX", "1256-PPP", 5.0, 2, 5000.0, -4, 100.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorSegundaManoPorcentajeBateriaFueraDeRangoPorArriba() { 
        new ElectricMoto("M-06", "Honda", "TBX", "1256-PPP", 5.0, 2, 5000.0, 150.0, 100.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorSegundaManoCapacidadBateriaFueraDeRangoPorAbajo() { 
        new ElectricMoto("M-06", "Honda", "TBX", "1256-PPP", 5.0, 2, 5000.0, 50.0, 1.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorSegundaManoCapacidadBateriaFueraDeRangoPorArriba() { 
        new ElectricMoto("M-06", "Honda", "TBX", "1256-PPP", 5.0, 2, 5000.0, 50.0, 100.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorSegundaManoOcupantesNegativos() { 
        new ElectricMoto("M-06", "Honda", "TBX", "1256-PPP", 5.0, -1, 5000.0, 50.0, 10.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorSegundaManoOcupantesFueraDeRangoPorAbajo() { 
        new ElectricMoto("M-06", "Honda", "TBX", "1256-PPP", 5.0, 0, 5000.0, 50.0, 10.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorSegundaManoOcupantesFueraDeRangoPorArriba() { 
        new ElectricMoto("M-06", "Honda", "TBX", "1256-PPP", 5.0, 7, 5000.0, 50.0, 10.0);
    }
    
    @Test (expected = NullPointerException.class)
    public void testConstructorIdNulo() {
    	moto = new ElectricMoto(null, "Kawasaki", "Ninja", "1234-CSP", 5.0, 2, 50.0, 10.0);
    }
    
    @Test
    public void testConstructorMarcaValido() {
    	assertEquals("Kawasaki", moto.getMarca());
    }
    
    @Test (expected = NullPointerException.class)
    public void testConstructorMarcaNulo() {
    	moto = new ElectricMoto("M-01", null, "Ninja", "1234-CSP", 5.0, 2, 50.0, 10.0);
    }
    
    @Test
    public void testConstructorModeloValido() {
    	assertEquals("Ninja", moto.getModelo());
    }
    
    @Test (expected = NullPointerException.class)
    public void testConstructorModeloNulo() {
    	moto = new ElectricMoto("M-01", "Kawasaki", null, "1234-CSP", 5.0, 2, 50.0, 10.0);
    }
    
    @Test
    public void testConstructorMatriculaValida() {
    	assertEquals("1234-CSP", moto.getMatricula());
    }
    
    @Test (expected = NullPointerException.class)
    public void testCnstructorMatriculaNulo() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", null, 5.0, 2, 50.0, 10.0);
    }
    @Test
    public void testConstructorConsumedioValido() {
    	assertEquals(5, moto.getConsumoMedio(), 0.01);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorCosumomedioNegativo() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", "1234-CSP", -5.0, 2, 50.0, 10.0);
    }
    
    @Test
    public void testConstructorNumOcupantesValido() {
    	assertEquals(2, moto.getNumOcupantes());
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorNumOcupantesNegativo() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", "1234-CSP", 5.0, -2, 50.0, 10.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorNumOcupantesFueraDeRangoPorAbajo() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", "1234-CSP", 5.0, 0, 50.0, 10.0);
    } 
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorNumOcupantesFueraDeRangoPorArriba() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", "1234-CSP", 5.0, 3, 50.0, 10.0);
    }
    
    @Test 
    public void testCOnstructorPorcentajeCargaBateriaValido() {
    	assertEquals(50, moto.getPorcentajeBateria(), 0.01);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorPorcentajeBateriaFueraNegativo() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", "1234-CSP", 5.0, 2, -50.0, 10.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testConstructorPorcentajeBateriaFueraDeRango() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", "1234-CSP", 5.0, 2, 150.0, 10.0);
    }
    
    @Test
    public void testConstructorCapacidadBateriaKW() {
    	assertEquals(10, moto.getCapacidadBateria(), 0.01);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testCOnstructorCapacidadBateriaKWNegativo() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", "1234-CSP", 5.0, 3, 50.0, -10.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testCOnstructorCapacidadBateriaKWFueraDeRangoPorDebajo() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", "1234-CSP", 5.0, 3, 50.0, 3.0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testCOnstructorCapacidadBateriaKWFueraDeRangoPorArriba() {
    	moto = new ElectricMoto("M-01", "Kawasaki", "Ninja", "1234-CSP", 5.0, 3, 50.0, 100.0);
    }
    
    @Test
    public void testGetPagoAlquiler() {
    	moto.setTarifaCargadorActual(2);
    	assertEquals(30.0, moto.getPagoAlquiler(20.0), 0.01);
    }
    
    @Test
    public void testGetPagoAlquilerSinCargar() {
    	ElectricMoto motoBateriaLlena = new ElectricMoto("M-02", "Kawasaki", "Ninja", "1234-CSS", 5.0, 2, 100.0, 10.0);
    	assertEquals(20.0, motoBateriaLlena.getPagoAlquiler(20.0), 0.01);
    }
    
    @Test
    public void testGetFianzaApagar() {
    	double fianzaOriginal = 100.0;
    	assertEquals(90.0, moto.getFianzaAPagar(fianzaOriginal), 0.01);
    }
    
    @Test
    public void testClonDiferenteObjeto() {
        ElectricMoto clon = moto.clone();
    	assertNotSame(moto, clon);
    }
    
    @Test
    public void testClonKmAlquiler() {
    	moto.realizarViaje(50.0);
        ElectricMoto clon = moto.clone();
    	assertEquals(moto.getKmAlquiler(), clon.getKmAlquiler(), 0.01);
    }
    
    @Test
    public void testClonCompatible() {
    	ElectricMoto clon = moto.clone();
    	assertTrue(clon.esCompatibleConCargador(cargadorAlterna));
    }
    
    @Test
    public void testClonIncompatible() {
    	ElectricMoto clon = moto.clone();
    	assertFalse(clon.esCompatibleConCargador(cargadorContinua));
    }
    
    @Test
    public void testCompatibilidadAlterna() {
    	assertTrue(moto.esCompatibleConCargador(cargadorAlterna));
    }
    
    @Test
    public void testIncompatibilidadContinua() {
    	assertFalse(moto.esCompatibleConCargador(cargadorContinua));
    }
    
    @Test
    public void testCompatibilidadNull() {
    	assertFalse(moto.esCompatibleConCargador(null));
    }
    
    @Test
    public void testToString() {
    	String texto = moto.toString();
    	assertTrue(texto.contains("ElectricMoto"));
    	assertTrue(texto.contains("M-01"));
    	assertTrue(texto.contains("Kawasaki"));
    	assertTrue(texto.contains("Ninja"));
    	assertTrue(texto.contains("1234-CSP"));
    	assertTrue(texto.contains("2"));
    	assertTrue(texto.contains("0"));
    	assertTrue(texto.contains("50.0%"));
        assertTrue(texto.contains("10.0 kW")); 
    }
    
    @Test
    public void testEqualsMismoObjeto() {
        assertTrue("Una moto debe ser igual a sí misma", moto.equals(moto));
    }

    @Test
    public void testEqualsMismoId() {
        ElectricMoto otraMoto = new ElectricMoto("M-01", "Honda", "CBR", "0000-ZZZ", 5.0, 2, 100.0, 10.0);
        assertTrue("Deben ser iguales si tienen el mismo ID", moto.equals(otraMoto));
        assertTrue("Debe ser simétrico", otraMoto.equals(moto));
    }

    @Test
    public void testEqualsDiferenteId() {
        ElectricMoto motoDistinta = new ElectricMoto("M-99", "Kawasaki", "Ninja", "1234-CSP", 5.0, 2, 50.0, 10.0);
        assertFalse(moto.equals(motoDistinta));
    }

    @Test
    public void testEqualsNull() {
        assertFalse(moto.equals(null));
    }

    @Test
    public void testEqualsDiferenteClase() {
        String noEsUnaMoto = "moto";
        assertFalse(moto.equals(noEsUnaMoto));
    }
    
}
