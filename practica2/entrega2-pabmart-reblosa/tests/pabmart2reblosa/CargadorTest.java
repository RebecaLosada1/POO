package pabmart2reblosa;
/**
 * @author pabmart2
 * @author reblosa
 */
import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import pabmartreblosa.Cargador;

public class CargadorTest {
	private Cargador cargador;
	
	@Before
	public void setUp() {
		cargador = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 7.0, 0.5);
	} 
	
	@Test
	public void testConstructorIdValido() {
		cargador = new Cargador("C-02", Cargador.TipoCorriente.ALTERNA, 7.0, 0.5);
		assertEquals("C-02", cargador.getId());
	}
	
	@Test (expected = NullPointerException.class)
	public void testConstructorIdNulo() {
		cargador = new Cargador(null, Cargador.TipoCorriente.ALTERNA, 7.0, 0.5);
	}
	
	@Test 
	public void testConstructorTipoCorrienteValido() {
		cargador = new Cargador("C-02", Cargador.TipoCorriente.CONTINUA, 23.0, 0.5);
		assertEquals(Cargador.TipoCorriente.CONTINUA, cargador.getTipoCorriente());
	}
	
	@Test (expected = NullPointerException.class)
	public void testConstructorTipoCorrienteNulo() {
		cargador = new Cargador("C-01", null, 7.0, 0.5);
	}
	
	@Test
	public void testConstructorAlternaPotenciaValido() {
		cargador = new Cargador("C-02", Cargador.TipoCorriente.CONTINUA, 23.0, 0.5);
		assertEquals(23.0, cargador.getPotenciaRecarga(), 0.01); 
	}
	
	@Test
    public void testConstructorAlternaLimiteInferiorExacto() {
        cargador = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 3.7, 0.5);
        assertEquals(3.7, cargador.getPotenciaRecarga(), 0.01);
    }
	
	@Test
    public void testConstructorAlternaLimiteSuperiorExacto() {
        cargador = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 22.0, 0.5);
        assertEquals(22.0, cargador.getPotenciaRecarga(), 0.01);
    }
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorAlternaPotenciaNegativa() {
		cargador = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, -7.0, 0.5);
	} 
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorAlternaPotenciaFueraDeRango() {
		cargador = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 76.0, 0.5);
	}
	
	@Test
	public void testCOnstructorContinuaPotenciaValida() {
		new Cargador("C-02", Cargador.TipoCorriente.CONTINUA, 23.0, 0.8);
	}
	
	@Test (expected = IllegalArgumentException.class)
    public void testConstructorContinuaLimiteExactoFalla() {
        new Cargador("C-02", Cargador.TipoCorriente.CONTINUA, 22.0, 0.8);
    }
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorContinuaPotenciaNegativa() {
		cargador = new Cargador("C-02", Cargador.TipoCorriente.CONTINUA, -7.0, 0.5);
	}
	 
	@Test
	public void testConstructorTarifaValida() {
		cargador = new Cargador("C-02", Cargador.TipoCorriente.CONTINUA, 23.0, 0.6);
		assertEquals(0.6, cargador.getPrecio(), 0.01);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testConstructorTarifaNegativa() {
		cargador = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 7.0, -0.5);
	}
	
	@Test
	public void testEsCargaRapidaTrue() {
		cargador = new Cargador("C-02", Cargador.TipoCorriente.CONTINUA, 30.0, 0.5);
		assertTrue(cargador.esCargaRapida());
	}
	
	@Test
	public void testEsCargaRapidaFalse() {
		assertFalse(cargador.esCargaRapida());
	}
	
	@Test
	public void testEsCargaSemiRapidaTrue() {
		assertTrue(cargador.esCargaSemirapida());
	}
	
	@Test
	public void testEsCargaSemiRapidaFalse() {
		cargador = new Cargador("C-02", Cargador.TipoCorriente.CONTINUA, 30.0, 0.5);
		assertFalse(cargador.esCargaSemirapida());
	}
	
	@Test
	public void testGetId() {
		assertEquals("C-01", cargador.getId());
	}
	
	@Test
	public void testGetTipoCorriente() {
		assertEquals(Cargador.TipoCorriente.ALTERNA, cargador.getTipoCorriente());
	}
	
	@Test 
	public void testGetPotenciaRecarga() {
		assertEquals(7, cargador.getPotenciaRecarga(), 0.01);
	}
	
	@Test
	public void testGetTarifa() {
		assertEquals(0.5, cargador.getPrecio(), 0.01);
	}
	
	@Test
    public void testToString() {
        String texto = cargador.toString();
        assertTrue(texto.contains("Cargador"));
        assertTrue(texto.contains("C-01"));
        assertTrue(texto.contains("ALTERNA"));
        assertTrue(texto.contains("7.0")); 
        assertTrue(texto.contains("0.5"));
    }
	
	@Test
    public void testClone() {
        Cargador original = new Cargador("C-Clone", Cargador.TipoCorriente.ALTERNA, 7.4, 0.4);
        Cargador copia = original.clone();
        assertNotSame(original, copia); 
        assertEquals(original.getId(), copia.getId());
        assertEquals(original.getPotenciaRecarga(), copia.getPotenciaRecarga(), 0.01);
    }
	
	@Test
    public void testEqualsMismoObjeto() {
        assertTrue(cargador.equals(cargador));
    }

    @Test
    public void testEqualsObjetosIdenticos() {
        Cargador cargador2 = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 7.0, 0.5);
        assertTrue(cargador.equals(cargador2));
    }

    @Test
    public void testEqualsDiferenteId() {
        Cargador cargador2 = new Cargador("C-99", Cargador.TipoCorriente.ALTERNA, 7.0, 0.5);
        assertFalse(cargador.equals(cargador2));
    }

    @Test
    public void testEqualsDiferentePotencia() {
        Cargador cargador2 = new Cargador("C-01", Cargador.TipoCorriente.ALTERNA, 11.0, 0.5);
        assertFalse(cargador.equals(cargador2));
    }

    @Test
    public void testEqualsNull() {
        assertFalse(cargador.equals(null));
    }

    @Test
    public void testEqualsOtraClase() {
        assertFalse(cargador.equals("Soy un String"));
    }
}
